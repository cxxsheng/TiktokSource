package X;

import Y.ACListenerS42S0100000_4;
import Y.ACListenerS72S0100000_35;
import Y.AConsumerS122S0100000_35;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.ixigua.create.publish.video.coverpick.cut.CoverDisplayPresenter;
import com.ixigua.create.publish.video.coverpick.cut.CoverMaskView;
import com.ixigua.create.publish.video.coverpick.cut.ExTextView;
import com.ixigua.create.publish.video.coverpick.cut.OperationService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.vesdk.VEImage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777140wEn extends AbstractC1778210wGW {
    public static final /* synthetic */ int z = 0;
    public C1777160wEp j;
    public ImageView k;
    public ExTextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f3746m;
    public SurfaceView n;
    public FrameLayout o;
    public OperationService p;
    public CoverDisplayPresenter q;
    public int s;
    public boolean v;
    public Bitmap w;
    public InterfaceC679930Qey y;
    public String r = "";

    /* renamed from: t, reason: collision with root package name */
    public String f3747t = "";
    public String u = "";
    public boolean x = true;

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
    }

    public final void LLLJL() {
        InterfaceC679930Qey interfaceC679930Qey = this.y;
        if (interfaceC679930Qey != null) {
            Intrinsics.checkNotNull(interfaceC679930Qey);
            if (interfaceC679930Qey.isShowing()) {
                InterfaceC679930Qey interfaceC679930Qey2 = this.y;
                Intrinsics.checkNotNull(interfaceC679930Qey2);
                interfaceC679930Qey2.dismiss();
            }
        }
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        VEImage vEImage;
        super.onDestroyView();
        try {
            C1327280kXD.LIZ = 0;
            C1327280kXD.LIZIZ(0);
            C1327280kXD.LIZJ = 0;
            OperationService operationService = this.p;
            C1777160wEp c1777160wEp = null;
            if (operationService != null) {
                C1777550wFS c1777550wFS = operationService.d;
                C1777560wFT c1777560wFT = c1777550wFS.LIZ;
                if (c1777560wFT != null && (vEImage = c1777560wFT.LIZIZ) != null) {
                    vEImage.LIZLLL();
                }
                c1777550wFS.LIZ = null;
            }
            LLLJL();
            CoverDisplayPresenter coverDisplayPresenter = this.q;
            if (coverDisplayPresenter != null) {
                coverDisplayPresenter.LJFF.dispose();
            }
            C1777160wEp c1777160wEp2 = this.j;
            if (c1777160wEp2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCoverEditPresenter");
            } else {
                c1777160wEp = c1777160wEp2;
            }
            c1777160wEp.LJFF.dispose();
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void vV(String str) {
        LLLJL();
        if (getContext() != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
            c1883160yzn.LIZJ = str;
            c1883160yzn.LIZLLL = false;
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1016, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            this.y = interfaceC679930QeyLIZ;
        }
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Resources resources;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1327280kXD.LIZ = 0;
        C1327280kXD.LIZIZ(0);
        C1327280kXD.LIZJ = 0;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null) {
            String string2 = arguments.getString("cover_project_id");
            if (string2 == null) {
                string2 = "";
            }
            this.r = string2;
            this.f3747t = arguments.getString("cover_edit_img_path");
            this.u = arguments.getString("cover_out_img_path");
            this.s = arguments.getInt("cover_edit_type");
            this.v = arguments.getBoolean("cover_image_is_horizontal", false);
            if ((TextUtils.isEmpty(this.f3747t) && TextUtils.isEmpty(this.r)) || TextUtils.isEmpty(this.u)) {
                return;
            }
            int i = this.s;
            if (i == 0) {
                if (!new File(this.f3747t).exists()) {
                    return;
                }
            } else if (i != 1 || StringUtils.isEmpty(this.r)) {
                return;
            }
            vV("");
            if (this.s == 0) {
                String str2 = this.f3747t;
                Intrinsics.checkNotNull(str2);
                C1777180wEr c1777180wErLIZIZ = C1770520w47.LIZIZ(str2, this.v);
                if (Math.min(c1777180wErLIZIZ.LJI, c1777180wErLIZIZ.LJII) <= 720) {
                    LLLJL();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = false;
                    try {
                        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(this.f3747t, options);
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (this.w != null) {
                        this.x = false;
                        C1777150wEo.LIZIZ = System.nanoTime();
                    }
                }
            }
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            OperationService operationService = new OperationService(context, getCoroutineContext());
            this.p = operationService;
            FragmentActivity activity = getActivity();
            int i2 = this.s;
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            this.j = new C1777160wEp(activity, operationService, i2, lifecycle, this.r, new ALambdaS866S0100000_35(this, 201));
            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._01j_res_0x7f0aafcf), "findViewById(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iq3);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.l = (ExTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.k = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._11__res_0x7f0ab633);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            this.f3746m = textView;
            SurfaceView surfaceView = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvCoverTitle");
                textView = null;
            }
            textView.getPaint().setFakeBoldText(true);
            ExTextView exTextView = this.l;
            if (exTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFinishTv");
                exTextView = null;
            }
            exTextView.getPaint().setFakeBoldText(true);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5be_res_0x7f0acb34);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.n = (SurfaceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5bf_res_0x7f0acb35);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.o = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            ImageView imageView = this.k;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvBack");
                imageView = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS42S0100000_4(this, 117));
            TextView textView2 = this.f3746m;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvCoverTitle");
                textView2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS42S0100000_4(this, 118));
            this.q = new CoverDisplayPresenter(operationService, new C1777190wEs(view));
            ExTextView exTextView2 = this.l;
            if (exTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFinishTv");
                exTextView2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(exTextView2, new ACListenerS72S0100000_35(this, 13));
            operationService.e.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS508S0200000_35(this, operationService, 20), 10));
            vV("");
            if (this.s == 0) {
                SurfaceView surfaceView2 = this.n;
                if (surfaceView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSurfaceView");
                } else {
                    surfaceView = surfaceView2;
                }
                String str3 = this.f3747t;
                Intrinsics.checkNotNull(str3);
                Context context2 = getContext();
                if (context2 != null && (resources = context2.getResources()) != null && (string = resources.getString(R.string.__res_0x7f11b8fb)) != null) {
                    str = string;
                }
                operationService.LIZIZ(new C1777400wFD(operationService, surfaceView, str3, str, this.v, this.x), new InterfaceC1777250wEy() { // from class: X.0wEq
                    @Override // X.InterfaceC1777250wEy
                    public final void LIZ(C1777240wEx response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                        C1777140wEn c1777140wEn = this.LIZ;
                        OperationService operationService2 = c1777140wEn.p;
                        Intrinsics.checkNotNull(operationService2);
                        C1777180wEr c1777180wEr = operationService2.c.LIZ().LJFF;
                        FrameLayout frameLayout = c1777140wEn.o;
                        FrameLayout frameLayout2 = null;
                        if (frameLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mSurfaceViewContainer");
                            frameLayout = null;
                        }
                        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                        int i3 = c1777180wEr.LIZIZ;
                        layoutParams.height = i3;
                        C1327280kXD.LIZ = i3;
                        FrameLayout frameLayout3 = c1777140wEn.o;
                        if (frameLayout3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mSurfaceViewContainer");
                            frameLayout3 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams);
                        SurfaceView surfaceView3 = c1777140wEn.n;
                        if (surfaceView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mSurfaceView");
                            surfaceView3 = null;
                        }
                        surfaceView3.getHolder().setFixedSize(c1777180wEr.LIZ, c1777180wEr.LIZIZ);
                        SurfaceView surfaceView4 = c1777140wEn.n;
                        if (surfaceView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mSurfaceView");
                            surfaceView4 = null;
                        }
                        surfaceView4.setVisibility(0);
                        CoverDisplayPresenter coverDisplayPresenter = c1777140wEn.q;
                        if (coverDisplayPresenter != null) {
                            C1777190wEs c1777190wEs = coverDisplayPresenter.LIZIZ;
                            c1777190wEs.getClass();
                            if (c1777180wEr.LIZ > 0 && c1777180wEr.LIZIZ > 0 && c1777180wEr.LIZLLL > 0 && c1777180wEr.LJFF > 0) {
                                CoverMaskView coverMaskView = c1777190wEs.LIZIZ;
                                coverMaskView.getClass();
                                RectF rectF = coverMaskView.g;
                                int i4 = c1777180wEr.LIZ;
                                int i5 = c1777180wEr.LIZLLL;
                                float f = (i4 - i5) / 2.0f;
                                float f2 = (i4 + i5) / 2.0f;
                                int i6 = c1777180wEr.LIZIZ;
                                int i7 = c1777180wEr.LJ;
                                float f3 = (i6 - i7) / 2.0f;
                                float f4 = (i6 + i7) / 2.0f;
                                if (rectF.left != f || rectF.top != f3 || rectF.right != f2 || rectF.bottom != f4) {
                                    rectF.set(f, f3, f2, f4);
                                    coverMaskView.i = null;
                                    coverMaskView.j = null;
                                }
                                RectF rectF2 = coverMaskView.h;
                                int i8 = c1777180wEr.LIZLLL;
                                int i9 = c1777180wEr.LIZIZ;
                                int i10 = i8 * i9;
                                int i11 = c1777180wEr.LJ;
                                int i12 = c1777180wEr.LIZ;
                                int i13 = i11 * i12;
                                if (i10 >= i13) {
                                    int i14 = i13 / i8;
                                    rectF2.left = 0.0f;
                                    rectF2.right = i12;
                                    rectF2.top = (i9 - i14) / 2.0f;
                                    rectF2.bottom = (i9 + i14) / 2.0f;
                                } else {
                                    int i15 = i10 / i11;
                                    rectF2.left = (i12 - i15) / 2.0f;
                                    rectF2.right = (i12 + i15) / 2.0f;
                                    rectF2.top = 0.0f;
                                    rectF2.bottom = i9;
                                }
                                C1327280kXD.LIZIZ(((int) rectF2.bottom) - ((int) rectF2.top));
                            }
                        }
                        FrameLayout frameLayout4 = c1777140wEn.o;
                        if (frameLayout4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mSurfaceViewContainer");
                        } else {
                            frameLayout2 = frameLayout4;
                        }
                        UIUtils.updateLayoutMargin(frameLayout2, -3, (int) (C1327280kXD.LIZJ - ((C1327280kXD.LIZ - C1327280kXD.LIZIZ) / 2.0d)), -3, -3);
                        this.LIZ.LLLJL();
                    }
                });
            }
            OperationService.LIZ(operationService, new C1777390wFC());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1777150wEo.LIZ = 0L;
        C1777150wEo.LJ = 0;
        C1777150wEo.LIZ = System.nanoTime();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4504, viewGroup, false);
    }
}
