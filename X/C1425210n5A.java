package X;

import android.content.Context;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n5A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1425210n5A {
    public final Context LIZ;
    public final LiveEffectContextFactoryDelegate$Type LIZIZ;
    public final LiveEffectScene LIZJ;
    public final String LIZLLL;
    public Sticker LJ;
    public final Map<String, String> LJFF;
    public final LinkedList<InterfaceC1424630n4E> LJI;
    public final C1431610nFU LJII;
    public boolean LJIIIIZZ;

    public final void LIZ() {
        if (this.LJI.isEmpty()) {
            this.LJIIIIZZ = false;
        }
        if (!this.LJIIIIZZ) {
            return;
        }
        this.LJI.remove().LIZ(this);
    }

    public C1425210n5A(Context context, LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene, String panel, Sticker sticker, Map<String, String> extra, LinkedList<InterfaceC1424630n4E> interceptors) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.LIZ = context;
        this.LIZIZ = type;
        this.LIZJ = scene;
        this.LIZLLL = panel;
        this.LJ = sticker;
        this.LJFF = extra;
        this.LJI = interceptors;
        this.LJII = new C1431610nFU();
        this.LJIIIIZZ = true;
    }
}
