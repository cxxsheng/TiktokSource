package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.voavhs.head.ScrollMoreText;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cc0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321370Cc0 extends PagerAdapter {
    public final List<ECUrlModel> a;
    public final C0CSY b;
    public final InterfaceC321340Cbx c;
    public final ScrollMoreText d;
    public final boolean e;
    public final Function1<C322170CdI, Unit> f;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, final int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        View viewInflate = View.inflate(container.getContext(), R.layout.__res_0x7f0d0cde, null);
        GenericDraweeView genericDraweeView = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yh2);
        ECUrlModel eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
        if (eCUrlModel != null) {
            Intrinsics.checkNotNull(genericDraweeView);
            ImageExtensionsKt.LJJIIZ(genericDraweeView, new C1886380z4z("ec_detail", "ec_product_header_image"));
        }
        ECFrescoHelper.bindImage(genericDraweeView, eCUrlModel);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new View.OnClickListener() { // from class: X.05Hj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1369205Hj.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1369205Hj viewOnClickListenerC1369205Hj, View view) {
                String simpleName;
                C0CSY c0csy = viewOnClickListenerC1369205Hj.a.b;
                if (c0csy != null) {
                    c0csy.LIZ(i);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1369205Hj.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.sk.SkuImageAdapter$instantiateItem$1", "com_bytedance_android_shopping_anchorv4_voavhs_head_sku_SkuImageAdapter$instantiateItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (this.d != null && i == this.a.size() - 1) {
            Intrinsics.checkNotNull(viewInflate);
            C322170CdI c322170CdI = new C322170CdI(viewInflate, this.c);
            this.f.invoke(c322170CdI);
            viewInflate = c322170CdI.LIZ(this.d, this.e);
        }
        container.addView(viewInflate);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
    }

    public C321370Cc0(List imageList, C321480CcB c321480CcB, InterfaceC321340Cbx interfaceC321340Cbx, ScrollMoreText scrollMoreText, boolean z, Function1 loadMoreUtilSetter) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        Intrinsics.checkNotNullParameter(loadMoreUtilSetter, "loadMoreUtilSetter");
        this.a = imageList;
        this.b = c321480CcB;
        this.c = interfaceC321340Cbx;
        this.d = scrollMoreText;
        this.e = z;
        this.f = loadMoreUtilSetter;
    }
}
