package X;

import android.graphics.drawable.Animatable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.widget.photodraweeview.PhotoDraweeView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vcj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753540vcj extends PagerAdapter {
    public final C1753580vcn a;
    public final List<C964870b6g> b;
    public boolean c;

    public final int LJJ() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        if (((ArrayList) this.b).size() == 1) {
            return ((ArrayList) this.b).size();
        }
        return 10000;
    }

    public C1753540vcj(C1753580vcn manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.a = manager;
        this.b = new ArrayList();
        this.c = true;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(obj, "obj");
        return Intrinsics.areEqual(view, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        UrlModel urlModel;
        PhotoDraweeView photoDraweeView;
        Intrinsics.checkNotNullParameter(container, "container");
        C964870b6g c964870b6g = (C964870b6g) ((ArrayList) this.b).get(i % LJJ());
        final PhotoDraweeView photoDraweeView2 = null;
        View viewInflate = View.inflate(container.getContext(), R.layout.__res_0x7f0d17e9, null);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tc8);
        if (c964870b6g != null) {
            final Function1<? super MotionEvent, Unit> function1 = c964870b6g.LIZIZ;
            if (function1 != null && (simpleDraweeView instanceof PhotoDraweeView) && (photoDraweeView = (PhotoDraweeView) simpleDraweeView) != null) {
                photoDraweeView.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: X.0vck
                    @Override // android.view.GestureDetector.OnDoubleTapListener
                    public final boolean onDoubleTapEvent(MotionEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        return false;
                    }

                    @Override // android.view.GestureDetector.OnDoubleTapListener
                    public final boolean onDoubleTap(MotionEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        function1.invoke(e);
                        return true;
                    }

                    @Override // android.view.GestureDetector.OnDoubleTapListener
                    public final boolean onSingleTapConfirmed(MotionEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        C1753540vcj c1753540vcj = this;
                        if (c1753540vcj.c) {
                            C1753580vcn.LIZJ(c1753540vcj.a, true, 2);
                            this.c = false;
                            return false;
                        }
                        c1753540vcj.a.LIZIZ();
                        this.c = true;
                        return false;
                    }
                });
            }
            final Function0<Unit> function0 = c964870b6g.LIZJ;
            if (function0 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(simpleDraweeView, new View.OnLongClickListener() { // from class: X.08QK
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, C08QK.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(C08QK c08qk, View view) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(c08qk.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.v.aut42.AutoScrollViewPagerAdapter$instantiateItem$mView$1$2$1", "com_ss_android_ugc_aweme_im_sdk_view_autoscrollviewpager_AutoScrollViewPagerAdapter$instantiateItem$mView$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        C1753580vcn.LIZJ(c08qk.a.a, false, 3);
                        function0.invoke();
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }
        }
        C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
        c555440Ljf.LIZ("cause_AutoScrollViewPagerAdapter");
        c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        c555440Ljf.LIZ.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        if (c964870b6g != null) {
            urlModel = c964870b6g.LIZ;
        } else {
            urlModel = null;
        }
        c555440Ljf.LIZ.setUrlModel(urlModel);
        if (simpleDraweeView instanceof PhotoDraweeView) {
            photoDraweeView2 = (PhotoDraweeView) simpleDraweeView;
        }
        c555440Ljf.LIZ.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0uy0
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
                IMLog.LIZJ("loadImage fail");
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                PhotoDraweeView photoDraweeView3;
                ImageInfo imageInfo = (ImageInfo) obj;
                super.onFinalImageSet(str, imageInfo, animatable);
                IMLog.i("loadImage final");
                if (imageInfo != null && (photoDraweeView3 = photoDraweeView2) != null) {
                    photoDraweeView3.update(imageInfo.getWidth(), imageInfo.getHeight());
                }
            }
        });
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        container.addView(viewInflate);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) obj);
    }
}
