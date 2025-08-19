package X;

import Y.ACListenerS9S0101000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0yVV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864380yVV extends C1864350yVS {
    public final List<C1864340yVR> LJIIJJI;
    public int LJIIL;

    @Override // com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow
    public final int LJ() {
        return R.layout.__res_0x7f0d1b75;
    }

    @Override // com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow
    public final C1864460yVd LIZLLL() {
        C1864460yVd c1864460yVd = new C1864460yVd();
        c1864460yVd.LIZ = MathKt__MathJVMKt.roundToInt(DuxUnitExtensionKt.LIZ(20.0f));
        c1864460yVd.LIZIZ = MathKt__MathJVMKt.roundToInt(DuxUnitExtensionKt.LIZ(20.0f));
        c1864460yVd.LIZJ = MathKt__MathJVMKt.roundToInt(DuxUnitExtensionKt.LIZ(2.0f));
        c1864460yVd.LIZLLL = MathKt__MathJVMKt.roundToInt(DuxUnitExtensionKt.LIZ(184.0f));
        c1864460yVd.LJ = MathKt__MathJVMKt.roundToInt(DuxUnitExtensionKt.LIZ(0.0f));
        c1864460yVd.LJFF = false;
        return c1864460yVd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1864380yVV(Context context, List<C1864340yVR> list) {
        super(context, list, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
        this.LJIIJJI = list;
    }

    @Override // X.C1864350yVS
    public final void LJIIJ(C1864340yVR itemData, int i) throws Throwable {
        ViewGroup viewGroup;
        boolean z;
        String strRelease;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.LIZ);
        View view = this.LIZLLL;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1d10, viewGroup, false);
        if (i == this.LJIIL) {
            z = true;
        } else {
            z = false;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setId(itemData.LIZ);
        SceneContextHookUtil.setViewInvokePoint(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "com.ss.android.ugc.aweme.im.sdk.workbench.detail.mission.view.WorkBenchSourcePopWindow.initItemView()");
        Object obj = itemData.LJII;
        if (obj != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(itemData.LJI, obj);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jsl);
        if (itemData.LIZIZ != -1 && imageView != null) {
            imageView.setImageDrawable(AppCompatResources.getDrawable(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), itemData.LIZIZ));
        }
        if (z) {
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        } else if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mfm);
        if (textView != null) {
            textView.setText(itemData.LIZLLL);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), itemData.LJ));
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已勾选, ");
            sb.append(itemData.LIZLLL);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = itemData.LIZLLL;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", ");
        sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, StringBuilderCache.release(sb2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS9S0101000_4(i, this, 5));
        new C0MXZ().LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        LinearLayout linearLayout = this.LIZJ;
        if (linearLayout != null) {
            linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i);
        }
    }
}
