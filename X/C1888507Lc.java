package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.commonui.UNABLE_NAME_EQUALS;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentSkin;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1888507Lc implements ToolbarMatchInterface {
    public static final /* synthetic */ int LJIILL = 0;
    public IImageModel LIZJ;
    public int LJFF;
    public IToolbarComponentSkin LJII;
    public Map<String, C07BE> LJIIIIZZ;
    public List<C1888407Lb> LJIIIZ;
    public List<C1888407Lb> LJIIJ;
    public boolean LJIIL;
    public String LJIILIIL;
    public int LIZ = -1;
    public String LIZIZ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public int LJI = 3;
    public final C1888607Ld LJIIJJI = new C1888607Ld();
    public boolean LJIILJJIL = true;

    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface
    public final boolean LIZ() {
        return this.LJIIL;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface
    public final boolean LIZLLL() {
        return this.LJIILJJIL;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface
    public final String getComponentExtra() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface
    public final int getComponentGroupId() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface
    public final int getComponentId() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface
    public final String getComponentName() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface
    public final boolean LJFF() {
        return this.LJIIJJI.LIZIZ;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface
    public final int getSource() {
        return this.LJIIJJI.LIZIZ ? 1 : 0;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface
    public final boolean LJ() {
        return Intrinsics.areEqual(this.LJIIJJI.LIZ, Boolean.TRUE);
    }

    public final int hashCode() {
        return (this.LIZ * 31) + this.LIZIZ.hashCode();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface
    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getComponentId());
        sb.append('-');
        sb.append(getComponentName());
        return StringBuilderCache.release(sb);
    }

    public final String toString() {
        if (this.LJIIJJI.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ);
            sb.append('(');
            sb.append(this.LIZ);
            sb.append("-msg)");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZIZ);
        sb2.append('(');
        sb2.append(this.LIZ);
        sb2.append(')');
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface
    public final void LIZJ(boolean z) {
        this.LJIILJJIL = z;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface
    public final void setExtraDataAfterCheck(Object obj) {
        this.LJIIJJI.LIZJ = obj;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface
    public final void updateExtraData(String extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZLLL = extra;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1888507Lc.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel");
        C1888507Lc c1888507Lc = (C1888507Lc) obj;
        if (this.LIZ != c1888507Lc.LIZ) {
            return false;
        }
        if (!Intrinsics.areEqual(UNABLE_NAME_EQUALS.INSTANCE.getValue(), Boolean.FALSE) || Intrinsics.areEqual(this.LIZIZ, c1888507Lc.LIZIZ)) {
            return true;
        }
        return false;
    }
}
