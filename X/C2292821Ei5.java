package X;

import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;

/* renamed from: X.1Ei5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2292821Ei5 extends C2293021EiP {
    public String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public BackgroundDrawable LIZLLL;

    public C2292821Ei5(ReadableMap readableMap) {
        this.LIZ = readableMap.getString("color", null);
        this.LIZIZ = readableMap.getInt("rangeStart", 0);
        this.LIZJ = readableMap.getInt("rangeEnd", 0);
    }
}
