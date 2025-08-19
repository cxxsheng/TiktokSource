package X;

import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.text2.edit.DTextStickerEditViewModelV2;
import com.ss.android.ugc.aweme.sticker.text2.edit.image.ImageTextStickerEditComponent;
import com.ss.android.ugc.aweme.sticker.text2.restore.TextStickerRestoreComponent;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS13S0401000_17;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SDX, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SDX implements C0S7A {
    public static final C0SDX LIZ = new C0SDX();

    @Override // X.C0S7A
    public final void LIZ(AlsComponentBuilder builder, AbstractC2274651Dts parentScene, InterfaceC738030SqU callback) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(ImageTextStickerEditComponent.class.getName());
        sb.append(" api ");
        sb.append(DTextStickerEditViewModelV2.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        builder.LIZ.LIZ(null, attachOption, null, DTextStickerEditViewModelV2.class, ImageTextStickerEditComponent.class, new ALambdaS13S0401000_17(new C0GW1(), builder, parentScene, R.id._4sd_res_0x7f0ac78e, callback, 1));
    }

    @Override // X.C0S7A
    public final void LIZIZ(AlsComponentBuilder builder, AbstractC2274651Dts parentScene, Function0 imageEditor, InterfaceC674130QPo funcGetter) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(imageEditor, "imageEditor");
        Intrinsics.checkNotNullParameter(funcGetter, "funcGetter");
        ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(CollectionsKt__CollectionsKt.listOf((Object[]) new BubbleItemType[]{BubbleItemType.EDIT, BubbleItemType.DELETE}), (List<String>) 223);
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(TextStickerRestoreComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC737380SpR.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        builder.LIZ.LIZ(null, attachOption, null, InterfaceC737380SpR.class, TextStickerRestoreComponent.class, new ALambdaS490S0200000_17(new C0GW1(), builder, 104));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("register component ");
        sb2.append(C1FGW.class.getName());
        sb2.append(" api ");
        sb2.append(InterfaceC737250SpE.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
        builder.LIZ.LIZ(null, attachOption, null, InterfaceC737250SpE.class, C1FGW.class, new ALambdaS240S0300000_17(new C0GW1(), builder, parentScene, 30));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("register component ");
        sb3.append(C733650SjQ.class.getName());
        sb3.append(" api ");
        sb3.append(InterfaceC734140SkD.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
        builder.LIZ.LIZ(null, attachOption, null, InterfaceC734140SkD.class, C733650SjQ.class, new ALambdaS240S0300000_17(new C0GW1(), builder, aLambdaS901S0100000_17, 31));
    }
}
