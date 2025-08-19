package com.bytedance.android.live.broadcast.cast.view;

import X.C1394005Qx;
import X.C1394105Qy;
import X.C1621630sBy;
import X.C639220OvV;
import Y.ACListenerS40S0100000_2;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CastFloatLittleDialog extends AlertDialog {
    public static boolean fold;
    public SurfaceView castFloatView;
    public C639220OvV castOptions;
    public int gravity;
    public boolean zoomStatus;
    public static final C1394105Qy Companion = new Object() { // from class: X.05Qy
    };
    public static int dialogWidth = (int) C1621630sBy.LIZIZ(80.0f);
    public static int dialogHeight = (int) C1621630sBy.LIZIZ(80.0f);

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        WindowManager.LayoutParams attributes2;
        C1394005Qx c1394005Qx;
        WindowManager.LayoutParams attributes3;
        WindowManager.LayoutParams attributes4;
        WindowManager.LayoutParams attributes5;
        WindowManager.LayoutParams attributes6;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d38c2);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 2);
        }
        Window window3 = getWindow();
        int i = 8;
        if (window3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 8);
        }
        C639220OvV c639220OvV = this.castOptions;
        if (c639220OvV == null || c639220OvV.LJIIL == null) {
            Window window4 = getWindow();
            if (window4 != null && (attributes2 = window4.getAttributes()) != null) {
                attributes2.width = dialogWidth;
            }
            Window window5 = getWindow();
            if (window5 != null && (attributes = window5.getAttributes()) != null) {
                attributes.height = dialogHeight;
            }
            if (this.gravity == 0) {
                this.gravity = 85;
            }
            Window window6 = getWindow();
            if (window6 != null) {
                window6.setGravity(this.gravity);
            }
        }
        C639220OvV c639220OvV2 = this.castOptions;
        if (c639220OvV2 != null && (c1394005Qx = c639220OvV2.LJIIL) != null) {
            if (c1394005Qx.LIZLLL != 0 && c1394005Qx.LJ != 0) {
                Window window7 = getWindow();
                if (window7 != null && (attributes6 = window7.getAttributes()) != null) {
                    attributes6.x = c1394005Qx.LIZLLL;
                }
                Window window8 = getWindow();
                if (window8 != null && (attributes5 = window8.getAttributes()) != null) {
                    attributes5.y = c1394005Qx.LJ;
                }
                this.gravity = 51;
            }
            Window window9 = getWindow();
            if (window9 != null) {
                window9.setGravity(this.gravity);
            }
            if (c1394005Qx.LIZIZ != 0 && c1394005Qx.LIZJ != 0) {
                Window window10 = getWindow();
                if (window10 != null && (attributes4 = window10.getAttributes()) != null) {
                    attributes4.width = c1394005Qx.LIZIZ;
                }
                Window window11 = getWindow();
                if (window11 != null && (attributes3 = window11.getAttributes()) != null) {
                    attributes3.height = c1394005Qx.LIZJ;
                }
            }
            ImageView imageView = (ImageView) findViewById(R.id._5gk_res_0x7f0acc02);
            if (c1394005Qx.LJFF) {
                i = 0;
            }
            imageView.setVisibility(i);
        }
        SurfaceView surfaceView = this.castFloatView;
        if (surfaceView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceView, new RelativeLayout.LayoutParams(-1, -1));
            ((ViewGroup) findViewById(R.id.wg3)).addView(surfaceView, 0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._5gk_res_0x7f0acc02), new ACListenerS40S0100000_2(this, 165));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastFloatLittleDialog(Context context, int i, C639220OvV c639220OvV, SurfaceView surfaceView) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.gravity = i;
        this.castOptions = c639220OvV;
        this.castFloatView = surfaceView;
    }
}
