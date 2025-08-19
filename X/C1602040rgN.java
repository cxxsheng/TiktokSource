package X;

import com.bytedance.live.zdanmaku.data.Danmaku;

/* renamed from: X.0rgN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final /* synthetic */ class C1602040rgN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Danmaku.State.values().length];
        LIZ = iArr;
        iArr[Danmaku.State.CREATED.ordinal()] = 1;
        iArr[Danmaku.State.PREPARE.ordinal()] = 2;
        iArr[Danmaku.State.VISIBLE.ordinal()] = 3;
        iArr[Danmaku.State.HIDDEN.ordinal()] = 4;
    }
}
