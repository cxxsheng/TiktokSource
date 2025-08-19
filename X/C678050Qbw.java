package X;

import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qbw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678050Qbw extends AbstractC2274651Dts implements InterfaceC680210QfQ, InterfaceC678110Qc2 {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680160QfL d;
    public SmartImageView e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        Activity activity = getActivity();
        if (activity != null && CreativePermissionManager.LJFF(17, activity)) {
            C2268221DjV.LIZ().LIZJ().LJIIIZ(3, this);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C678050Qbw.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C678050Qbw.class, "bottomRootApi", "getBottomRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C678050Qbw.class, "poiRecordMobComponent", "getPoiRecordMobComponent()Lcom/ss/android/ugc/aweme/poi/content/component/PoiRecordMobApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void LLJJIJIIJIL() {
        CreativeMonitorExperiment.LJII("click_upload_entrance", new ALambdaS489S0200000_16(this, (C678050Qbw) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", "click_shoot_page_album_btn")), (Map<String, String>) 107));
        C680160QfL c680160QfL = this.d;
        KProperty<?>[] kPropertyArr = f;
        InterfaceC681980QiH interfaceC681980QiH = (InterfaceC681980QiH) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC681980QiH != null) {
            interfaceC681980QiH.OU(true);
        }
        C688270QsQ.LJ = "click_shoot_page_album_btn";
        C688270QsQ.LIZIZ = "click_shoot_page_album";
        C688270QsQ.LIZ = "comment_shoot_page";
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) this.c.getValue(this, kPropertyArr[1]);
        if (interfaceC689590QuY != null) {
            String string = getString(R.string.__res_0x7f110e56);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            interfaceC689590QuY.E6(0, string);
        }
    }

    public C678050Qbw(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC681980QiH.class);
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        CreativeMonitorExperiment.LJII("content_source_btn_show", new ALambdaS489S0200000_16(this, (C678050Qbw) MapsKt__MapsKt.mapOf(TuplesKt.to("page_name", "comment_shoot_page"), TuplesKt.to("show_type", "album_button")), (Map<String, String>) 107));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t9r);
        if (duxTextView != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                duxTextView.setTypeface(Typeface.create(duxTextView.getTypeface(), LivePhotoEditExperiments.DEFAULT, false));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(duxTextView, this, 872));
        }
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t9q);
        if (smartImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS16S0200000_2(smartImageView, this, 873));
        } else {
            smartImageView = null;
        }
        this.e = smartImageView;
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2999, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC678110Qc2
    public final void LJJZZIII(boolean z, int i, List<MediaModel> list, AbstractC678180Qc9 mediaRefreshType) {
        MediaModel mediaModel;
        Intrinsics.checkNotNullParameter(mediaRefreshType, "mediaRefreshType");
        if (this.e != null && z) {
            if (i == 1 || i == 5 || i == 3 || i == 4) {
                if (list != null && (mediaModel = (MediaModel) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(FileAdapterUtils.LJII(mediaModel.getFileLocalUriPath()).toString());
                    lightenImageRequestBuilderLoad.into(this.e);
                    lightenImageRequestBuilderLoad.display();
                } else {
                    SmartImageView smartImageView = this.e;
                    if (smartImageView == null) {
                        return;
                    }
                    smartImageView.setActualImageResource(R.drawable.__res_0x7f084d36);
                }
            }
        }
    }
}
