package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yVS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1864350yVS extends BasePopWindow {
    public final List<C1864340yVR> LJIIIZ;
    public C08QN LJIIJ;

    @Override // com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow
    public void LJFF() throws Throwable {
        super.LJFF();
        Iterator<T> it = this.LJIIIZ.iterator();
        int i = 0;
        while (it.hasNext()) {
            LJIIJ((C1864340yVR) it.next(), i);
            i++;
        }
    }

    public void LJIIJ(C1864340yVR itemData, int i) throws Throwable {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.LIZ);
        View view = this.LIZLLL;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1b11, viewGroup, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setId(itemData.LIZ);
        SceneContextHookUtil.setViewInvokePoint(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "com.ss.android.ugc.aweme.message.widget.popview.view.BaseItemPopWindow.initItemView()");
        Object obj = itemData.LJII;
        if (obj != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(itemData.LJI, obj);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jsl);
        if (imageView != null && itemData.LIZIZ != -1) {
            Drawable drawable = AppCompatResources.getDrawable(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), itemData.LIZIZ);
            if (itemData.LJFF != -1 && drawable != null) {
                DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), itemData.LJFF));
            }
            imageView.setImageDrawable(drawable);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mfm);
        if (textView != null) {
            textView.setText(itemData.LIZLLL);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), itemData.LJ));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(itemData.LIZLLL);
        sb.append(", ");
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS42S0100000_4(this, 421));
        new C0MXZ().LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Integer num = itemData.LJIIIIZZ;
        if (num != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().width = num.intValue();
        }
        LinearLayout linearLayout = this.LIZJ;
        if (linearLayout != null) {
            linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1864350yVS(Context mContext, List<C1864340yVR> mItemList, int i) {
        super(mContext, i);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mItemList, "mItemList");
        this.LJIIIZ = mItemList;
    }
}
