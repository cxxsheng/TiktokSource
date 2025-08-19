package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292510BRu extends C292520BRv {
    public final ILinkmicInteractItem LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C292510BRu(String name, IImageModel icon, ILinkmicInteractItem interactItem) {
        super(interactItem.getType(), icon, name);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        this.LJ = interactItem;
    }
}
