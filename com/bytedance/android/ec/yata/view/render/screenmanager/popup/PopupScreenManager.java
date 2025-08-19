package com.bytedance.android.ec.yata.view.render.screenmanager.popup;

import X.C0E6Y;
import X.C0E75;
import X.C0E7K;
import X.C1A9A;
import X.C2348591Gpq;
import X.C363360E6h;
import X.InterfaceC1830020xc5;
import X.InterfaceC363490E6u;
import X.InterfaceC363520E6x;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.store.core.RenderTreeStruct;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes53.dex */
public final class PopupScreenManager implements C0E75 {
    public static final /* synthetic */ KProperty[] LJIIIIZZ;
    public final FrameLayout LIZ;
    public final List<C1A9A> LIZIZ;
    public final Set<String> LIZJ;
    public final Lazy LIZLLL;
    public final YaTaInstance LJ;
    public final InterfaceC1830020xc5 LJFF;
    public final C0E7K LJI;
    public final C363360E6h LJII;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PopupScreenManager.class), "popupBizCallback", "getPopupBizCallback()Lcom/bytedance/android/ec/yata/common/biz/ability/IYataAbilityProvider$IYataProcessCallback;");
        Reflection.property1(propertyReference1Impl);
        LJIIIIZZ = new KProperty[]{propertyReference1Impl};
    }

    public final InterfaceC363520E6x LIZIZ() {
        Lazy lazy = this.LIZLLL;
        KProperty[] kPropertyArr = LJIIIIZZ;
        return (InterfaceC363520E6x) lazy.getValue();
    }

    public static boolean LIZJ(RenderTreeStruct renderTreeStruct) {
        NodeData nodeData;
        C0E6Y c0e6yLIZ = renderTreeStruct.LIZIZ.LIZ();
        Object obj = null;
        if (c0e6yLIZ != null && (nodeData = c0e6yLIZ.getNodeInfo().getNodeData()) != null) {
            Object objLJIIIZ = nodeData.LJIIIZ("state", Reflection.getOrCreateKotlinClass(String.class));
            if (objLJIIIZ instanceof String) {
                obj = objLJIIIZ;
            }
        }
        return Intrinsics.areEqual(obj, "open");
    }

    public static Pair LIZLLL(C1A9A c1a9a) {
        C0E6Y c0e6yLIZ;
        RenderTreeStruct renderTreeStruct;
        InterfaceC363490E6u interfaceC363490E6u;
        C2348591Gpq c2348591Gpq = (C2348591Gpq) c1a9a.getConfig().getData();
        if (c2348591Gpq != null && (renderTreeStruct = c2348591Gpq.LIZIZ) != null && (interfaceC363490E6u = renderTreeStruct.LIZIZ) != null) {
            c0e6yLIZ = interfaceC363490E6u.LIZ();
        } else {
            c0e6yLIZ = null;
        }
        View viewOptView = c1a9a.optView();
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("header", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOptView, R.id.pjt)), TuplesKt.to("body", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOptView, R.id.wme)), TuplesKt.to("footer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOptView, R.id.pil)));
        if (c0e6yLIZ == null) {
            return null;
        }
        return TuplesKt.to(c0e6yLIZ, mapMapOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0217  */
    @Override // X.C0E75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.ec.yata.store.core.YataStoreData r26, java.util.List<com.bytedance.android.ec.yata.store.core.RenderTreeStruct> r27) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.yata.view.render.screenmanager.popup.PopupScreenManager.LIZ(com.bytedance.android.ec.yata.store.core.YataStoreData, java.util.List):void");
    }

    public PopupScreenManager(YaTaInstance yaTaInstance, InterfaceC1830020xc5 interfaceC1830020xc5, C0E7K c0e7k, C363360E6h c363360E6h) {
        this.LJ = yaTaInstance;
        this.LJFF = interfaceC1830020xc5;
        this.LJI = c0e7k;
        this.LJII = c363360E6h;
        FrameLayout frameLayout = new FrameLayout(yaTaInstance.LJI());
        frameLayout.setId(R.id.ub7);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.android.ec.yata.view.render.screenmanager.popup.PopupScreenManager.<init>()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        this.LIZ = frameLayout;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new LinkedHashSet();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(this, 0));
    }
}
