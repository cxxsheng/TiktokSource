package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveAnchorMusicEffectTaskManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424450n3w implements InterfaceC1424080n3L {
    public final String LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;

    @Override // X.InterfaceC1424080n3L
    public final boolean isFinished() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1424080n3L
    public final Map<String, Object> getResult() {
        if (this.LIZLLL.length() == 0) {
            return new LinkedHashMap();
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(this.LIZIZ, this.LIZLLL));
    }

    public C1424450n3w(String urlPath) {
        Intrinsics.checkNotNullParameter(urlPath, "urlPath");
        this.LIZ = urlPath;
        this.LIZIZ = "cover";
        this.LIZLLL = "";
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0n3y] */
    @Override // X.InterfaceC1424080n3L
    public final void LIZ(final C1424090n3M callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        C0POS.LIZ(this.LIZ, null, new C0POV() { // from class: X.0n3y
            @Override // X.C0POV
            public final void onFail(String fileName, String path) {
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                Intrinsics.checkNotNullParameter(path, "path");
                this.LIZ.LIZJ = true;
                callBack.onFinish();
            }

            @Override // X.C0POV
            public final void LIZ(String fileName, String path) {
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                Intrinsics.checkNotNullParameter(path, "path");
                C1424450n3w c1424450n3w = this.LIZ;
                c1424450n3w.LIZLLL = path;
                c1424450n3w.LIZJ = true;
                c1424450n3w.getClass();
                callBack.onFinish();
                ((ArrayList) LiveAnchorMusicEffectTaskManager.LIZLLL).add(path);
            }
        }, 2);
    }
}
