package com.byted.mgl.minigame.merge.interaction.container;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.interaction.game.api.container.IGameContainer;
import com.bytedance.interaction.game.api.container.IGameContainerDelegate;
import com.bytedance.interaction.game.api.container.IGameContainerProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractionGameContainerProvider implements IGameContainerProvider {
    @Override // com.bytedance.interaction.game.api.container.IGameContainerProvider
    public IGameContainer provideGameContainer(FragmentActivity activity, IGameContainerDelegate iGameContainerDelegate, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(str);
        if (schemaInfo == null) {
            return null;
        }
        return new InteractionGameActivityProxy(activity, iGameContainerDelegate, schemaInfo);
    }
}
