package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSRuntimeException;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D6G, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D6G {
    public static InterfaceC336630D1m LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C336620D1l.LJFF == 0) {
            try {
                InterfaceC336630D1m interfaceC336630D1m = new InterfaceC336630D1m() { // from class: X.1EjZ
                    public static Boolean LJ;
                    public RenderScript LIZ;
                    public ScriptIntrinsicBlur LIZIZ;
                    public Allocation LIZJ;
                    public Allocation LIZLLL;

                    @Override // X.InterfaceC336630D1m
                    public final void release() {
                        Allocation allocation = this.LIZJ;
                        if (allocation != null) {
                            allocation.destroy();
                            this.LIZJ = null;
                        }
                        Allocation allocation2 = this.LIZLLL;
                        if (allocation2 != null) {
                            allocation2.destroy();
                            this.LIZLLL = null;
                        }
                        ScriptIntrinsicBlur scriptIntrinsicBlur = this.LIZIZ;
                        if (scriptIntrinsicBlur != null) {
                            scriptIntrinsicBlur.destroy();
                            this.LIZIZ = null;
                        }
                        RenderScript renderScript = this.LIZ;
                        if (renderScript != null) {
                            renderScript.destroy();
                            this.LIZ = null;
                        }
                    }

                    @Override // X.InterfaceC336630D1m
                    public final void LIZIZ(Bitmap bitmap, Bitmap bitmap2) {
                        this.LIZJ.copyFrom(bitmap);
                        this.LIZIZ.setInput(this.LIZJ);
                        this.LIZIZ.forEach(this.LIZLLL);
                        this.LIZLLL.copyTo(bitmap2);
                    }

                    @Override // X.InterfaceC336630D1m
                    public final boolean LIZ(Context context2, Bitmap bitmap, float f) {
                        boolean z;
                        if (this.LIZ == null) {
                            try {
                                RenderScript renderScriptCreate = RenderScript.create(context2);
                                this.LIZ = renderScriptCreate;
                                this.LIZIZ = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                            } catch (RSRuntimeException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.blu2.and5", "pre2", "android/renderscript/RSRuntimeException", ProfileManager.VERSION);
                                if (LJ == null && context2 != null) {
                                    if ((context2.getApplicationInfo().flags & 2) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    LJ = Boolean.valueOf(z);
                                }
                                if (LJ == Boolean.TRUE) {
                                    throw e;
                                }
                                release();
                                return false;
                            }
                        }
                        this.LIZIZ.setRadius(f);
                        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.LIZ, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                        this.LIZJ = allocationCreateFromBitmap;
                        this.LIZLLL = Allocation.createTyped(this.LIZ, allocationCreateFromBitmap.getType());
                        return true;
                    }
                };
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                interfaceC336630D1m.LIZ(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 4.0f);
                interfaceC336630D1m.release();
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                C336620D1l.LJFF = 3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.blu2.blu3", "gbluimp", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (C336620D1l.LJFF == 0) {
            try {
                ClassLoader classLoader = C0D6G.class.getClassLoader();
                Intrinsics.checkNotNull(classLoader);
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader, "androidx.renderscript.RenderScript");
                InterfaceC336630D1m interfaceC336630D1m2 = new InterfaceC336630D1m() { // from class: X.1Eja
                    public static Boolean LJ;
                    public RenderScript LIZ;
                    public ScriptIntrinsicBlur LIZIZ;
                    public Allocation LIZJ;
                    public Allocation LIZLLL;

                    @Override // X.InterfaceC336630D1m
                    public final void release() {
                        Allocation allocation = this.LIZJ;
                        if (allocation != null) {
                            allocation.destroy();
                            this.LIZJ = null;
                        }
                        Allocation allocation2 = this.LIZLLL;
                        if (allocation2 != null) {
                            allocation2.destroy();
                            this.LIZLLL = null;
                        }
                        ScriptIntrinsicBlur scriptIntrinsicBlur = this.LIZIZ;
                        if (scriptIntrinsicBlur != null) {
                            scriptIntrinsicBlur.destroy();
                            this.LIZIZ = null;
                        }
                        RenderScript renderScript = this.LIZ;
                        if (renderScript != null) {
                            renderScript.destroy();
                            this.LIZ = null;
                        }
                    }

                    @Override // X.InterfaceC336630D1m
                    public final void LIZIZ(Bitmap bitmap, Bitmap bitmap2) {
                        this.LIZJ.copyFrom(bitmap);
                        this.LIZIZ.setInput(this.LIZJ);
                        this.LIZIZ.forEach(this.LIZLLL);
                        this.LIZLLL.copyTo(bitmap2);
                    }

                    @Override // X.InterfaceC336630D1m
                    public final boolean LIZ(Context context2, Bitmap bitmap, float f) {
                        boolean z;
                        if (this.LIZ == null) {
                            try {
                                RenderScript renderScriptCreate = RenderScript.create(context2);
                                this.LIZ = renderScriptCreate;
                                this.LIZIZ = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                            } catch (RSRuntimeException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.blu2.and7", "pre2", "android/renderscript/RSRuntimeException", ProfileManager.VERSION);
                                if (LJ == null && context2 != null) {
                                    if ((context2.getApplicationInfo().flags & 2) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    LJ = Boolean.valueOf(z);
                                }
                                if (LJ == Boolean.TRUE) {
                                    throw e;
                                }
                                release();
                                return false;
                            }
                        }
                        this.LIZIZ.setRadius(f);
                        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.LIZ, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                        this.LIZJ = allocationCreateFromBitmap;
                        this.LIZLLL = Allocation.createTyped(this.LIZ, allocationCreateFromBitmap.getType());
                        return true;
                    }
                };
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                interfaceC336630D1m2.LIZ(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, 4.0f);
                interfaceC336630D1m2.release();
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.recycle();
                C336620D1l.LJFF = 1;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc1.vo.blu2.blu3", "gbluimp", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (C336620D1l.LJFF == 0) {
            try {
                ClassLoader classLoader2 = C0D6G.class.getClassLoader();
                Intrinsics.checkNotNull(classLoader2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader2, "android.support.v8.renderscript.RenderScript");
                InterfaceC336630D1m interfaceC336630D1m3 = new InterfaceC336630D1m() { // from class: X.1Ejb
                    public static Boolean LJ;
                    public RenderScript LIZ;
                    public ScriptIntrinsicBlur LIZIZ;
                    public Allocation LIZJ;
                    public Allocation LIZLLL;

                    @Override // X.InterfaceC336630D1m
                    public final void release() {
                        Allocation allocation = this.LIZJ;
                        if (allocation != null) {
                            allocation.destroy();
                            this.LIZJ = null;
                        }
                        Allocation allocation2 = this.LIZLLL;
                        if (allocation2 != null) {
                            allocation2.destroy();
                            this.LIZLLL = null;
                        }
                        ScriptIntrinsicBlur scriptIntrinsicBlur = this.LIZIZ;
                        if (scriptIntrinsicBlur != null) {
                            scriptIntrinsicBlur.destroy();
                            this.LIZIZ = null;
                        }
                        RenderScript renderScript = this.LIZ;
                        if (renderScript != null) {
                            renderScript.destroy();
                            this.LIZ = null;
                        }
                    }

                    @Override // X.InterfaceC336630D1m
                    public final void LIZIZ(Bitmap bitmap, Bitmap bitmap2) {
                        this.LIZJ.copyFrom(bitmap);
                        this.LIZIZ.setInput(this.LIZJ);
                        this.LIZIZ.forEach(this.LIZLLL);
                        this.LIZLLL.copyTo(bitmap2);
                    }

                    @Override // X.InterfaceC336630D1m
                    public final boolean LIZ(Context context2, Bitmap bitmap, float f) {
                        boolean z;
                        if (this.LIZ == null) {
                            try {
                                RenderScript renderScriptCreate = RenderScript.create(context2);
                                this.LIZ = renderScriptCreate;
                                this.LIZIZ = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                            } catch (RSRuntimeException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.blu2.sup9", "pre2", "android/renderscript/RSRuntimeException", ProfileManager.VERSION);
                                if (LJ == null && context2 != null) {
                                    if ((context2.getApplicationInfo().flags & 2) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    LJ = Boolean.valueOf(z);
                                }
                                if (LJ == Boolean.TRUE) {
                                    throw e;
                                }
                                release();
                                return false;
                            }
                        }
                        this.LIZIZ.setRadius(f);
                        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.LIZ, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                        this.LIZJ = allocationCreateFromBitmap;
                        this.LIZLLL = Allocation.createTyped(this.LIZ, allocationCreateFromBitmap.getType());
                        return true;
                    }
                };
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3, "createBitmap(...)");
                interfaceC336630D1m3.LIZ(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3, 4.0f);
                interfaceC336630D1m3.release();
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3.recycle();
                C336620D1l.LJFF = 2;
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.a.sh.anc1.vo.blu2.blu3", "gbluimp", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (C336620D1l.LJFF == 0) {
            C336620D1l.LJFF = -1;
        }
        int i = C336620D1l.LJFF;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return new InterfaceC336630D1m() { // from class: X.0Ce2
                        @Override // X.InterfaceC336630D1m
                        public final boolean LIZ(Context context2, Bitmap bitmap, float f) {
                            return false;
                        }

                        @Override // X.InterfaceC336630D1m
                        public final void LIZIZ(Bitmap bitmap, Bitmap bitmap2) {
                        }

                        @Override // X.InterfaceC336630D1m
                        public final void release() {
                        }
                    };
                }
                return new InterfaceC336630D1m() { // from class: X.1EjZ
                    public static Boolean LJ;
                    public RenderScript LIZ;
                    public ScriptIntrinsicBlur LIZIZ;
                    public Allocation LIZJ;
                    public Allocation LIZLLL;

                    @Override // X.InterfaceC336630D1m
                    public final void release() {
                        Allocation allocation = this.LIZJ;
                        if (allocation != null) {
                            allocation.destroy();
                            this.LIZJ = null;
                        }
                        Allocation allocation2 = this.LIZLLL;
                        if (allocation2 != null) {
                            allocation2.destroy();
                            this.LIZLLL = null;
                        }
                        ScriptIntrinsicBlur scriptIntrinsicBlur = this.LIZIZ;
                        if (scriptIntrinsicBlur != null) {
                            scriptIntrinsicBlur.destroy();
                            this.LIZIZ = null;
                        }
                        RenderScript renderScript = this.LIZ;
                        if (renderScript != null) {
                            renderScript.destroy();
                            this.LIZ = null;
                        }
                    }

                    @Override // X.InterfaceC336630D1m
                    public final void LIZIZ(Bitmap bitmap, Bitmap bitmap2) {
                        this.LIZJ.copyFrom(bitmap);
                        this.LIZIZ.setInput(this.LIZJ);
                        this.LIZIZ.forEach(this.LIZLLL);
                        this.LIZLLL.copyTo(bitmap2);
                    }

                    @Override // X.InterfaceC336630D1m
                    public final boolean LIZ(Context context2, Bitmap bitmap, float f) {
                        boolean z;
                        if (this.LIZ == null) {
                            try {
                                RenderScript renderScriptCreate = RenderScript.create(context2);
                                this.LIZ = renderScriptCreate;
                                this.LIZIZ = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                            } catch (RSRuntimeException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.blu2.and5", "pre2", "android/renderscript/RSRuntimeException", ProfileManager.VERSION);
                                if (LJ == null && context2 != null) {
                                    if ((context2.getApplicationInfo().flags & 2) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    LJ = Boolean.valueOf(z);
                                }
                                if (LJ == Boolean.TRUE) {
                                    throw e;
                                }
                                release();
                                return false;
                            }
                        }
                        this.LIZIZ.setRadius(f);
                        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.LIZ, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                        this.LIZJ = allocationCreateFromBitmap;
                        this.LIZLLL = Allocation.createTyped(this.LIZ, allocationCreateFromBitmap.getType());
                        return true;
                    }
                };
            }
            return new InterfaceC336630D1m() { // from class: X.1Ejb
                public static Boolean LJ;
                public RenderScript LIZ;
                public ScriptIntrinsicBlur LIZIZ;
                public Allocation LIZJ;
                public Allocation LIZLLL;

                @Override // X.InterfaceC336630D1m
                public final void release() {
                    Allocation allocation = this.LIZJ;
                    if (allocation != null) {
                        allocation.destroy();
                        this.LIZJ = null;
                    }
                    Allocation allocation2 = this.LIZLLL;
                    if (allocation2 != null) {
                        allocation2.destroy();
                        this.LIZLLL = null;
                    }
                    ScriptIntrinsicBlur scriptIntrinsicBlur = this.LIZIZ;
                    if (scriptIntrinsicBlur != null) {
                        scriptIntrinsicBlur.destroy();
                        this.LIZIZ = null;
                    }
                    RenderScript renderScript = this.LIZ;
                    if (renderScript != null) {
                        renderScript.destroy();
                        this.LIZ = null;
                    }
                }

                @Override // X.InterfaceC336630D1m
                public final void LIZIZ(Bitmap bitmap, Bitmap bitmap2) {
                    this.LIZJ.copyFrom(bitmap);
                    this.LIZIZ.setInput(this.LIZJ);
                    this.LIZIZ.forEach(this.LIZLLL);
                    this.LIZLLL.copyTo(bitmap2);
                }

                @Override // X.InterfaceC336630D1m
                public final boolean LIZ(Context context2, Bitmap bitmap, float f) {
                    boolean z;
                    if (this.LIZ == null) {
                        try {
                            RenderScript renderScriptCreate = RenderScript.create(context2);
                            this.LIZ = renderScriptCreate;
                            this.LIZIZ = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                        } catch (RSRuntimeException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.blu2.sup9", "pre2", "android/renderscript/RSRuntimeException", ProfileManager.VERSION);
                            if (LJ == null && context2 != null) {
                                if ((context2.getApplicationInfo().flags & 2) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                LJ = Boolean.valueOf(z);
                            }
                            if (LJ == Boolean.TRUE) {
                                throw e;
                            }
                            release();
                            return false;
                        }
                    }
                    this.LIZIZ.setRadius(f);
                    Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.LIZ, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                    this.LIZJ = allocationCreateFromBitmap;
                    this.LIZLLL = Allocation.createTyped(this.LIZ, allocationCreateFromBitmap.getType());
                    return true;
                }
            };
        }
        return new InterfaceC336630D1m() { // from class: X.1Eja
            public static Boolean LJ;
            public RenderScript LIZ;
            public ScriptIntrinsicBlur LIZIZ;
            public Allocation LIZJ;
            public Allocation LIZLLL;

            @Override // X.InterfaceC336630D1m
            public final void release() {
                Allocation allocation = this.LIZJ;
                if (allocation != null) {
                    allocation.destroy();
                    this.LIZJ = null;
                }
                Allocation allocation2 = this.LIZLLL;
                if (allocation2 != null) {
                    allocation2.destroy();
                    this.LIZLLL = null;
                }
                ScriptIntrinsicBlur scriptIntrinsicBlur = this.LIZIZ;
                if (scriptIntrinsicBlur != null) {
                    scriptIntrinsicBlur.destroy();
                    this.LIZIZ = null;
                }
                RenderScript renderScript = this.LIZ;
                if (renderScript != null) {
                    renderScript.destroy();
                    this.LIZ = null;
                }
            }

            @Override // X.InterfaceC336630D1m
            public final void LIZIZ(Bitmap bitmap, Bitmap bitmap2) {
                this.LIZJ.copyFrom(bitmap);
                this.LIZIZ.setInput(this.LIZJ);
                this.LIZIZ.forEach(this.LIZLLL);
                this.LIZLLL.copyTo(bitmap2);
            }

            @Override // X.InterfaceC336630D1m
            public final boolean LIZ(Context context2, Bitmap bitmap, float f) {
                boolean z;
                if (this.LIZ == null) {
                    try {
                        RenderScript renderScriptCreate = RenderScript.create(context2);
                        this.LIZ = renderScriptCreate;
                        this.LIZIZ = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                    } catch (RSRuntimeException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.blu2.and7", "pre2", "android/renderscript/RSRuntimeException", ProfileManager.VERSION);
                        if (LJ == null && context2 != null) {
                            if ((context2.getApplicationInfo().flags & 2) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            LJ = Boolean.valueOf(z);
                        }
                        if (LJ == Boolean.TRUE) {
                            throw e;
                        }
                        release();
                        return false;
                    }
                }
                this.LIZIZ.setRadius(f);
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.LIZ, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                this.LIZJ = allocationCreateFromBitmap;
                this.LIZLLL = Allocation.createTyped(this.LIZ, allocationCreateFromBitmap.getType());
                return true;
            }
        };
    }
}
