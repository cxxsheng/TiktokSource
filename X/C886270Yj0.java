package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Yj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886270Yj0 extends RecyclerView.Adapter<C783700Uhx> {
    public List<Word> a;
    public boolean b;
    public RecomWordData c;
    public int d;
    public final String e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C886270Yj0() {
        List<Word> listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList(...)");
        this.a = listEmptyList;
        this.d = -1;
        this.e = "single";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d30ef, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C783700Uhx(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        String strOptString;
        CommentExtraInfo extraInfo;
        String relInfo;
        C783700Uhx holder = (C783700Uhx) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final Word word = this.a.get(i);
        if (this.b) {
            C886070Yig.LIZ(word, i, this.c, this.d, this.e);
        }
        final String word2 = word.getWord();
        holder.b.setMaxEms(10);
        holder.b.setText(word2);
        holder.b.setSingleLine(true);
        holder.b.setEllipsize(TextUtils.TruncateAt.END);
        holder.c.setVisibility(8);
        if (i == this.a.size() - 1) {
            holder.a.setVisibility(0);
        } else {
            holder.a.setVisibility(8);
        }
        try {
            Params params = word.getParams();
            if (params == null || (extraInfo = params.getExtraInfo()) == null || (relInfo = extraInfo.getRelInfo()) == null || (strOptString = new JSONObject(relInfo).optString("words_image")) == null) {
                strOptString = "";
            }
            if (strOptString.length() > 0) {
                holder.c.setVisibility(0);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strOptString);
                lightenImageRequestBuilderLoad.into(holder.c);
                lightenImageRequestBuilderLoad.display();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.rec109.eco31", "obivhol", "java/lang/Exception", ProfileManager.VERSION);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(holder.itemView, new AbstractC1070060dqL() { // from class: X.0gfe
            /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0445  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x0493  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x04a3  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x04ad  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x04e5  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x051b  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x051d  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0521  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0524  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0526  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0529  */
            @Override // X.AbstractC1070060dqL
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(android.view.MotionEvent r266, android.view.View r267) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1959
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1178750gfe.LIZLLL(android.view.MotionEvent, android.view.View):void");
            }
        });
    }
}
