package X;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PAD_KEYBOARD_V3_OPTIMIZE;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1900107Po {
    public final InterfaceC1900607Pt LIZ;
    public List<InterfaceC1900307Pq> LIZIZ;

    public final void LIZIZ(InterfaceC1900307Pq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<InterfaceC1900307Pq> list = this.LIZIZ;
        if (list != null) {
            ((ArrayList) list).remove(listener);
        }
    }

    public C1900107Po(ViewGroup viewGroup) {
        InterfaceC1900607Pt interfaceC1900607PtLIZJ = AnonymousClass0701.LIZ().LIZJ(viewGroup);
        this.LIZ = interfaceC1900607PtLIZJ == null ? new C1HU5() { // from class: X.1HU4
            public int LIZLLL;
            public int LJ;

            public final void LIZIZ(int i, Context context) {
                int iMin;
                if (C1621630sBy.LJI() != null && C1621630sBy.LJI().getResources().getConfiguration().orientation == 1) {
                    if (VSSettingKeys.LIVE_KEYBOARD_STATUS_BAR_HEIGHT_ADAPT.getValue().booleanValue()) {
                        if (this.LJ == 0) {
                            this.LJ = C1503405np.LIZ(context);
                        }
                        iMin = Math.max(i, Math.max(C1621630sBy.LJIL() - this.LJ, C1621630sBy.LJJI()));
                    } else {
                        iMin = Math.max(i, Math.max(C1621630sBy.LJIL(), C1621630sBy.LJJI()));
                    }
                } else {
                    iMin = Math.min(i, Math.min(C1621630sBy.LJIL(), C1621630sBy.LJJI()));
                }
                this.LIZLLL = iMin;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set max height: ");
                sb.append(i);
                sb.append(", after set: ");
                sb.append(this.LIZLLL);
                C1582890rBU.LIZIZ(StringBuilderCache.release(sb));
            }

            @Override // X.C1HU5, X.InterfaceC1900607Pt
            public final C1900507Ps onBeforeMeasure(Context context, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                int size = View.MeasureSpec.getSize(i);
                if (LIZ(size, context)) {
                    C1582890rBU.LIZIZ("on adapter vivo returen");
                    return null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lastHeight:");
                sb.append(this.LIZJ);
                sb.append("  maxHeight:");
                sb.append(this.LIZLLL);
                sb.append("   height:");
                sb.append(size);
                C1582890rBU.LIZIZ(StringBuilderCache.release(sb));
                if (LiveConfigSettingKeysCollection$LIVE_PAD_KEYBOARD_V3_OPTIMIZE.INSTANCE.getValue().booleanValue() && PadConfigUtils.LIZ() && size == 0) {
                    return null;
                }
                if (this.LIZJ == 0) {
                    this.LIZJ = size;
                    if (this.LIZLLL == 0) {
                        LIZIZ(size, context);
                    }
                    C1582890rBU.LIZIZ("on last height == 0 return");
                    return null;
                }
                if (size > this.LIZLLL) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("on height bigger than last screent height return height : ");
                    sb2.append(size);
                    sb2.append(" \t lastscreenheight ");
                    sb2.append(this.LIZLLL);
                    C1582890rBU.LIZIZ(StringBuilderCache.release(sb2));
                    LIZIZ(size, context);
                }
                if (this.LIZJ == size) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("on last height equals height return height: ");
                    sb3.append(this.LIZJ);
                    C1582890rBU.LIZIZ(StringBuilderCache.release(sb3));
                    return null;
                }
                int i2 = this.LIZLLL - size;
                this.LIZJ = size;
                Float value = VSSettingKeys.LIVE_KEYBOARD_CHECK_THRESHOLD.getValue();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("offset:");
                sb4.append(i2);
                sb4.append(" threshold:");
                Intrinsics.checkNotNull(value);
                sb4.append(C1752906my.LIZ(context, value.floatValue()));
                C1582890rBU.LIZIZ(StringBuilderCache.release(sb4));
                float f = i2;
                float fLIZ = C1752906my.LIZ(context, value.floatValue());
                boolean z = true;
                if (f > fLIZ) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("软键盘显示 diff:");
                    sb5.append(i2);
                    C1582890rBU.LIZIZ(StringBuilderCache.release(sb5));
                } else {
                    Configuration configuration = context.getResources().getConfiguration();
                    Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
                    if (PadConfigUtils.LIZ() && VSSettingKeys.JUDGE_KEYBOARD_QWERTY.getValue().booleanValue() && configuration.keyboard == 2 && f > C1752906my.LIZ(context, 48.0f)) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("软键盘显示，连接外接键盘 diff ");
                        sb6.append(i2);
                        C1582890rBU.LIZIZ(StringBuilderCache.release(sb6));
                    } else {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("软键盘隐藏,diff:");
                        sb7.append(i2);
                        C1582890rBU.LIZIZ(StringBuilderCache.release(sb7));
                        z = false;
                    }
                }
                int iAbs = Math.abs(i2);
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("datas : lastheight ");
                sb8.append(this.LIZJ);
                sb8.append(", offset ");
                sb8.append(i2);
                sb8.append(", isvisible ");
                sb8.append(z);
                C1582890rBU.LIZIZ(StringBuilderCache.release(sb8));
                return new C1900507Ps(z, iAbs);
            }
        } : interfaceC1900607PtLIZJ;
    }

    public final void LIZ(InterfaceC1900307Pq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZIZ == null) {
            this.LIZIZ = new ArrayList();
        }
        List<InterfaceC1900307Pq> list = this.LIZIZ;
        if (list != null) {
            list.add(listener);
        }
    }

    public final void LIZJ(boolean z, int i) {
        List<InterfaceC1900307Pq> list = this.LIZIZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                InterfaceC1900307Pq interfaceC1900307Pq = (InterfaceC1900307Pq) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("visiable:");
                sb.append(z);
                sb.append("keyboardHeight:");
                sb.append(i);
                ALogger.i("ReplayKeyboardObservable", StringBuilderCache.release(sb));
                interfaceC1900307Pq.updateSoftKeyboardState(z, i);
            }
        }
    }
}
