package X;

import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eB5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1082920eB5 extends AbstractC1069060doj {
    public String LJFF = "common";
    public C1084170eD6 LJI;

    public abstract String LJ();

    public abstract int LJI();

    public String LJFF() {
        return this.LJFF;
    }

    public AbstractC1082920eB5() {
        SceneType sceneType = SceneType.all;
    }

    public void LJII(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJFF = str;
    }
}
