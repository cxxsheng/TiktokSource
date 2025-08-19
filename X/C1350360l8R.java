package X;

import Y.ACListenerS40S0100000_2;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.DiversionSongInfo;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import com.ss.android.ugc.aweme.ui.DspLargeFontUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l8R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350360l8R extends BaseAdapter<Object> {
    public final Function1<DialogTouchArea, Unit> x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public C1350360l8R(Function1<? super DialogTouchArea, Unit> onListTouchAreaTouchListener) {
        Intrinsics.checkNotNullParameter(onListTouchAreaTouchListener, "onListTouchAreaTouchListener");
        this.x = onListTouchAreaTouchListener;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return this.mItems.get(i) instanceof DiversionSongInfo ? 1 : 0;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d241e, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C1350370l8S(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d241e, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C1350370l8S(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1350370l8S c1350370l8S;
        String string;
        if (getBasicItemViewType(i) == 1 && (viewHolder instanceof C1350370l8S) && (c1350370l8S = (C1350370l8S) viewHolder) != null) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.apibean.DiversionSongInfo");
            DiversionSongInfo data = (DiversionSongInfo) obj;
            boolean z = this.y;
            Function1<DialogTouchArea, Unit> onListTouchAreaTouchListener = this.x;
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(onListTouchAreaTouchListener, "onListTouchAreaTouchListener");
            c1350370l8S.a.setText(String.valueOf(i + 1));
            c1350370l8S.b.setText(data.getName());
            TextView textView = c1350370l8S.c;
            List<String> artistNames = data.getArtistNames();
            String albumName = data.getAlbumName();
            if (artistNames == null || artistNames.isEmpty()) {
                string = "";
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                for (String str : artistNames) {
                    if (stringBuffer.length() > 0) {
                        stringBuffer.append("\u200f, ");
                    }
                    stringBuffer.append(str);
                }
                string = stringBuffer.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            if (string.length() > 0 && !TextUtils.isEmpty(albumName)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string);
                sb.append(" · ");
                sb.append(albumName);
                albumName = StringBuilderCache.release(sb);
            } else if (string.length() > 0) {
                albumName = string;
            } else if (TextUtils.isEmpty(albumName) || albumName == null) {
                albumName = "";
            }
            textView.setText(albumName);
            if (StringExtKt.isNotNullOrEmpty(data.getType())) {
                c1350370l8S.d.setVisibility(0);
                c1350370l8S.d.setText(data.getType());
                c1350370l8S.d.setContentDescription(data.getType());
            } else {
                c1350370l8S.d.setVisibility(8);
            }
            if (z) {
                Lazy lazy = DspLargeFontUtils.LIZ;
                DspLargeFontUtils.LIZJ(c1350370l8S.a);
                DspLargeFontUtils.LIZJ(c1350370l8S.b);
                DspLargeFontUtils.LIZJ(c1350370l8S.c);
                DspLargeFontUtils.LIZJ(c1350370l8S.d);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1350370l8S.itemView, new ACListenerS40S0100000_2(onListTouchAreaTouchListener, (Function1<? super View, Unit>) 1927));
        }
    }
}
