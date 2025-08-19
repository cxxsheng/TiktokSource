package Y;

import X.C0HZA;
import X.C1110460etV;
import X.C1114520f03;
import X.C1116820f3l;
import X.C1154170g20;
import X.C439260H4f;
import X.InterfaceC1116860f3p;
import X.InterfaceC1116930f3w;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.nle.editor_jni.INLEListenerGetImage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.service.SettingsListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.ui.UserProfileActivity;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import com.ss.android.ugc.pendant.IVideoPendant;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class ARunnableS159S0200000_25 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$5(ARunnableS159S0200000_25 aRunnableS159S0200000_25) {
        C1154170g20.uV((C1154170g20) aRunnableS159S0200000_25.l0, (View) aRunnableS159S0200000_25.l1);
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$7(ARunnableS159S0200000_25 aRunnableS159S0200000_25) throws IOException {
        ((BoeUtils) aRunnableS159S0200000_25.l0).LIZ((Context) aRunnableS159S0200000_25.l1);
    }

    public static final void run$8(ARunnableS159S0200000_25 aRunnableS159S0200000_25) {
        ((SettingsListener) aRunnableS159S0200000_25.l0).update(aRunnableS159S0200000_25.l1);
    }

    public static final void run$0(ARunnableS159S0200000_25 aRunnableS159S0200000_25) {
        INLEListenerGetImage iNLEListenerGetImage = (INLEListenerGetImage) aRunnableS159S0200000_25.l0;
        C1114520f03 this$0 = (C1114520f03) aRunnableS159S0200000_25.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (iNLEListenerGetImage != null) {
            iNLEListenerGetImage.LIZ(null, -1, -1, -1, 0.0f);
        }
        this$0.LJII = null;
    }

    public static final void run$4(ARunnableS159S0200000_25 aRunnableS159S0200000_25) {
        Aweme aweme = (Aweme) aRunnableS159S0200000_25.l0;
        IVideoPendant iVideoPendant = (IVideoPendant) aRunnableS159S0200000_25.l1;
        if (aweme != null && aweme.isLive()) {
            iVideoPendant.hidePendant(false, false);
        } else {
            iVideoPendant.showPendant(false, false);
        }
    }

    public static final void run$6(ARunnableS159S0200000_25 aRunnableS159S0200000_25) {
        ((Bundle) aRunnableS159S0200000_25.l1).putString("task_id", ((UserProfileActivity) aRunnableS159S0200000_25.l0).getIntent().getStringExtra("task_id"));
    }

    public static final void run$2(ARunnableS159S0200000_25 aRunnableS159S0200000_25) {
        Boolean boolValueOf;
        C1116820f3l this$0 = (C1116820f3l) aRunnableS159S0200000_25.l0;
        Context context = (Context) aRunnableS159S0200000_25.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC1116930f3w interfaceC1116930f3w = C1110460etV.LIZIZ;
        if (interfaceC1116930f3w == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(interfaceC1116930f3w.isWidgetInstalled(this$0.LIZ.LIZIZ));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryRequestPinWidget: key is ");
        sb.append(this$0.LIZ.LIZIZ);
        sb.append(", result ");
        sb.append(boolValueOf);
        C0HZA.LJI("XiaomiPermissionWidgetStrategy", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            C439260H4f.LIZIZ(context, this$0.LIZ.LIZJ, true);
        }
    }

    public static final void run$3(ARunnableS159S0200000_25 aRunnableS159S0200000_25) {
        Boolean boolValueOf;
        C1116820f3l this$0 = (C1116820f3l) aRunnableS159S0200000_25.l0;
        Context context = (Context) aRunnableS159S0200000_25.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
        InterfaceC1116930f3w interfaceC1116930f3w = C1110460etV.LIZIZ;
        if (interfaceC1116930f3w != null && (boolValueOf = Boolean.valueOf(interfaceC1116930f3w.isWidgetInstalled(this$0.LIZ.LIZIZ))) != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryRequestPinWidget: key is ");
            sb.append(this$0.LIZ.LIZIZ);
            sb.append(", result ");
            sb.append(zBooleanValue);
            C0HZA.LJI("XiaomiPermissionWidgetStrategy", StringBuilderCache.release(sb));
            if (zBooleanValue) {
                C439260H4f.LIZIZ(context, this$0.LIZ.LIZJ, true);
                return;
            }
            InterfaceC1116860f3p interfaceC1116860f3p = this$0.LIZ.LJIIIZ;
            if (interfaceC1116860f3p != null) {
                interfaceC1116860f3p.onClickClose();
            }
            C439260H4f.LIZIZ(context, this$0.LIZ.LIZJ, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01cd A[Catch: all -> 0x0229, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0018, B:6:0x0024, B:8:0x002e, B:11:0x003b, B:13:0x0042, B:15:0x0048, B:17:0x004f, B:18:0x0053, B:20:0x0059, B:22:0x0066, B:24:0x006c, B:26:0x0076, B:29:0x007d, B:31:0x0085, B:34:0x008a, B:36:0x0098, B:37:0x009d, B:39:0x00f2, B:41:0x00f6, B:50:0x0109, B:51:0x010b, B:48:0x0103, B:49:0x0106, B:54:0x0112, B:56:0x0127, B:57:0x013d, B:59:0x0141, B:60:0x0143, B:62:0x01c8, B:65:0x01cd, B:68:0x01df), top: B:85:0x0016 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$1(Y.ARunnableS159S0200000_25 r11) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS159S0200000_25.run$1(Y.ARunnableS159S0200000_25):void");
    }

    public ARunnableS159S0200000_25(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public ARunnableS159S0200000_25(Context context, Bundle bundle, C1116820f3l c1116820f3l, int i) {
        this.$t = i;
        this.l0 = c1116820f3l;
        this.l1 = context;
    }
}
