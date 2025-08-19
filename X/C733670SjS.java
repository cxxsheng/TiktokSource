package X;

import android.content.Context;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SjS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733670SjS {
    public final Function0<Context> LIZ;
    public final Function1<String, InterfaceC733950Sju> LIZIZ;
    public final Function0<InterfaceC733660SjR> LIZJ;
    public final Function1<String, Integer> LIZLLL;
    public final Function1<String, List<BubbleItemType>> LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final Function0<InterfaceC732900SiD> LJII;
    public final Function0<String> LJIIIIZZ;
    public final Function0<InterfaceC733770Sjc> LJIIIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C733670SjS) {
            return CheckNpe.checkEqual(((C733670SjS) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextStickerComponentConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public static C733670SjS LIZ(C733670SjS c733670SjS, Function0 function0, Function1 function1, Function0 function02, Function1 function12, Function1 function13, boolean z, Function0 function03, int i) {
        boolean z2;
        Function0<String> cacheDir;
        Function0 veEditor = function03;
        boolean z3 = z;
        Function1 bubbleItems = function13;
        Function1 duration = function12;
        Function0 templateEditor = function02;
        Function1 stickerContainerService = function1;
        Function0 context = function0;
        if ((i & 1) != 0) {
            context = c733670SjS.LIZ;
        }
        if ((i & 2) != 0) {
            stickerContainerService = c733670SjS.LIZIZ;
        }
        if ((i & 4) != 0) {
            templateEditor = c733670SjS.LIZJ;
        }
        if ((i & 8) != 0) {
            duration = c733670SjS.LIZLLL;
        }
        if ((i & 16) != 0) {
            bubbleItems = c733670SjS.LJ;
        }
        if ((i & 32) != 0) {
            z2 = c733670SjS.LJFF;
        } else {
            z2 = false;
        }
        if ((i & 64) != 0) {
            z3 = c733670SjS.LJI;
        }
        if ((i & 128) != 0) {
            veEditor = c733670SjS.LJII;
        }
        Function0<InterfaceC733770Sjc> editor = null;
        if ((i & 256) != 0) {
            cacheDir = c733670SjS.LJIIIIZZ;
        } else {
            cacheDir = null;
        }
        if ((i & 512) != 0) {
            editor = c733670SjS.LJIIIZ;
        }
        c733670SjS.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerContainerService, "stickerContainerService");
        Intrinsics.checkNotNullParameter(templateEditor, "templateEditor");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(bubbleItems, "bubbleItems");
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        Intrinsics.checkNotNullParameter(editor, "editor");
        return new C733670SjS(context, stickerContainerService, templateEditor, duration, bubbleItems, z2, z3, veEditor, cacheDir, editor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C733670SjS(Function0<? extends Context> context, Function1<? super String, ? extends InterfaceC733950Sju> stickerContainerService, Function0<? extends InterfaceC733660SjR> templateEditor, Function1<? super String, Integer> duration, Function1<? super String, ? extends List<? extends BubbleItemType>> bubbleItems, boolean z, boolean z2, Function0<? extends InterfaceC732900SiD> veEditor, Function0<String> cacheDir, Function0<? extends InterfaceC733770Sjc> editor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerContainerService, "stickerContainerService");
        Intrinsics.checkNotNullParameter(templateEditor, "templateEditor");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(bubbleItems, "bubbleItems");
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.LIZ = context;
        this.LIZIZ = stickerContainerService;
        this.LIZJ = templateEditor;
        this.LIZLLL = duration;
        this.LJ = bubbleItems;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = veEditor;
        this.LJIIIIZZ = cacheDir;
        this.LJIIIZ = editor;
    }
}
