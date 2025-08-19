package com.bytedance.android.blender.base.core.render;

import X.C029E;
import X.C0DU9;
import X.C0O4L;
import X.C0O4N;
import X.C192187100o;
import X.C1AAG;
import X.C1EGO;
import X.C1EGP;
import X.InterfaceC2282831EGw;
import android.content.Context;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.RefType;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class BlenderViewService extends C029E implements InterfaceC2282831EGw {
    public final WeakReference<C1EGP> LIZIZ;
    public String LIZJ;
    public final Map<String, AnnieXLynxView> LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    @Override // X.InterfaceC2282831EGw
    public final void LJJJZ() {
        ((LinkedHashMap) this.LIZLLL).clear();
    }

    @Override // X.InterfaceC2282831EGw
    public final AnnieXLynxView LJIJJ() {
        return (AnnieXLynxView) ((LinkedHashMap) this.LIZLLL).get(this.LIZJ);
    }

    @Override // X.C029E, X.C0OLA
    public final void destory() {
        super.destory();
        ((LinkedHashMap) this.LIZLLL).clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlenderViewService(WeakReference<C1EGP> blenderContext) {
        super(blenderContext);
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        this.LIZIZ = blenderContext;
        this.LIZLLL = new LinkedHashMap();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 26));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 25));
    }

    public final AnnieXLynxView LJJLIIIJILLIZJL(Context context, String str) {
        final C1EGO c1ego;
        try {
            C1EGP c1egp = this.LIZIZ.get();
            if (c1egp != null) {
                c1ego = (C1EGO) c1egp.getService(C1EGO.class);
            } else {
                c1ego = null;
            }
            Pair pairLIZ = C0O4L.LIZ("", str, context, new C0O4N() { // from class: X.1EGY
                @Override // X.C0O4N
                public final void onPrepareTemplateEnd() {
                    C1EGO c1ego2 = c1ego;
                    if (c1ego2 != null) {
                        c1ego2.onPrepareTemplateEnd();
                    }
                }

                @Override // X.C0O4N
                public final void onPrepareTemplateStart() {
                    C1EGO c1ego2 = c1ego;
                    if (c1ego2 != null) {
                        c1ego2.onPrepareTemplateStart();
                    }
                }
            });
            if (pairLIZ != null) {
                LJJLIIIJJI(str, (AnnieXLynxView) pairLIZ.getSecond(), (AnnieXLynxModel) pairLIZ.getFirst());
                C1EGP c1egp2 = this.LIZIZ.get();
                if (c1egp2 != null) {
                    AnnieXLynxView annieXLynxView = (AnnieXLynxView) pairLIZ.getSecond();
                    int i = AnnieXLynxView.w;
                    annieXLynxView.registerService(C1EGP.class, c1egp2, RefType.WEAK);
                }
            } else {
                pairLIZ = null;
            }
            if (pairLIZ == null) {
                return null;
            }
            return (AnnieXLynxView) pairLIZ.getSecond();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ren.ble2", "clyv", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[engine][block] createLynxView error", th);
            return null;
        }
    }

    public final void LJJLIIIJJI(String str, AnnieXLynxView annieXLynxView, AnnieXLynxModel annieXLynxModel) {
        if (str != null && annieXLynxView != null && annieXLynxModel != null) {
            annieXLynxView.setTag(R.id.b03, new C1AAG(null, annieXLynxModel, false));
            this.LIZLLL.put(str, annieXLynxView);
        } else {
            Logger.LIZIZ("[engine][block] lynx empty error", null);
        }
    }

    @Override // X.InterfaceC2282831EGw
    public final AnnieXLynxView LJJIIZ(BlenderBaseLynxViewType type, Context context, String schema) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            AnnieXLynxView annieXLynxView = (AnnieXLynxView) ((LinkedHashMap) this.LIZLLL).get(schema);
            if (annieXLynxView != null) {
                String str = Logger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[engine][block] create lynx view, source=cache,schema=");
                sb.append(schema);
                Logger.LJ(StringBuilderCache.release(sb), "GetLynxView");
                if (annieXLynxView.getParent() != null) {
                    C0DU9.LIZ(annieXLynxView);
                    return annieXLynxView;
                }
                return annieXLynxView;
            }
            String str2 = Logger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[engine][block] create lynx view, source=new,schema=");
            sb2.append(schema);
            Logger.LJ(StringBuilderCache.release(sb2), "CreateNewLynxView");
            int i = C192187100o.LIZ[type.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return LJJLIIIJILLIZJL(context, schema);
                }
                throw new NoWhenBranchMatchedException();
            }
            return LJJLIIIJILLIZJL(context, schema);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ren.ble2", "glyv", "java/lang/Throwable", ProfileManager.VERSION);
            String str3 = Logger.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[engine][block] getLynxView schema=");
            sb3.append(schema);
            sb3.append(", error");
            Logger.LIZIZ(StringBuilderCache.release(sb3), th);
            return null;
        }
    }
}
