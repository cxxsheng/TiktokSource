package X;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PZX, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PZX extends RecyclerView.Adapter<C0PZY> {
    public static final TranslateAnimation e;
    public static final AlphaAnimation f;
    public final boolean a;
    public final boolean b;
    public final List<MusicPanel> c = new ArrayList();
    public final AnimationSet d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    static {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, C1621630sBy.LIZJ(20.0f), 0.0f);
        translateAnimation.setDuration(437L);
        translateAnimation.setStartOffset(271L);
        e = translateAnimation;
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(437L);
        alphaAnimation.setStartOffset(271L);
        f = alphaAnimation;
    }

    public final void LLLLIL(List<MusicPanel> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvPreviewSongsAdapter setContent:");
        sb.append(list.size());
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C0PZX.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(list);
        notifyDataSetChanged();
    }

    public C0PZX(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.addAnimation(e);
        animationSet.addAnimation(f);
        this.d = animationSet;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) throws Throwable {
        int iLJIIJ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(p0.getContext()), R.layout.__res_0x7f0d3c43, p0, false);
        if (this.a) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setPadding(0, 0, 0, 0);
        } else if (this.b) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setPadding(0, C1621630sBy.LIZJ(10.0f), 0, C1621630sBy.LIZJ(10.0f));
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        if (layoutParams != null) {
            if (this.a) {
                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(48);
            } else if (this.b) {
                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(44);
            } else {
                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(52);
            }
            layoutParams.height = iLJIIJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        }
        return new C0PZY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0PZY p0 = (C0PZY) viewHolder;
        Intrinsics.checkNotNullParameter(p0, "p0");
        MusicPanel panel = (MusicPanel) ((ArrayList) this.c).get(i);
        int i2 = C0PZY.e;
        p0.getClass();
        Intrinsics.checkNotNullParameter(panel, "panel");
        p0.i2(false);
        p0.d = panel.getMusic().LJIILIIL();
        String strLJIJJ = panel.getMusic().LJIJJ();
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        SpannableString spannableString = new SpannableString(C1621630sBy.LJJIIJ(R.string.__res_0x7f119d6d, strLJIJJ, panel.getMusic().LJIIJ()));
        int length = strLJIJJ.length();
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(-1);
        p0.d = panel.getMusic().LJIILIIL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 0, length, 34);
        p0.b.setMaxWidth(C1621630sBy.LIZJ(158.0f));
        p0.b.setText(spannableString);
        if (panel.getState() == 4) {
            p0.c.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f27));
            p0.c.setClickable(false);
        } else {
            p0.h2();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(p0.c, C05F3.LIZ(500L, new ALambdaS478S0200000_5(panel, p0, 35)));
    }
}
