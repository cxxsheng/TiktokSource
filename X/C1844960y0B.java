package X;

import com.aweme.im.platform.host.model.pad.IMPadComponent;

/* renamed from: X.0y0B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1844960y0B {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMPadComponent.Type.values().length];
        try {
            iArr[IMPadComponent.Type.IPadDialogAdapter.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[IMPadComponent.Type.IPadInnerCloseDialogAdapter.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[IMPadComponent.Type.IPadTopBarDialogAdapter.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[IMPadComponent.Type.IPadCustomDialogAdapter.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[IMPadComponent.Type.IPadBubblyDialogAdapter.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        LIZ = iArr;
    }
}
