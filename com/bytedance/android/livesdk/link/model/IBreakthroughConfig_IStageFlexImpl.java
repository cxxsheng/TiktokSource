package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AW8;
import com.bytedance.android.livesdk.link.model.IBreakthroughConfig;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBreakthroughConfig_IStageFlexImpl extends FlexModelBase<IBreakthroughConfig.IStage> implements IBreakthroughConfig.IStage, C07WH {
    public final String endAnimationUrl;
    public final String endAtmosphereUrl;
    public final long targetScore;

    public IBreakthroughConfig_IStageFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBreakthroughConfig.IStage.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBreakthroughConfig.IStage
    public String getEndAnimationUrl() {
        FlexDataNode dataNode = getDataNode();
        IBreakthroughConfig.IStage.Companion.getClass();
        return (String) dataNode.get(C0AW8.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBreakthroughConfig.IStage
    public String getEndAtmosphereUrl() {
        FlexDataNode dataNode = getDataNode();
        IBreakthroughConfig.IStage.Companion.getClass();
        return (String) dataNode.get(C0AW8.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBreakthroughConfig.IStage
    public long getTargetScore() {
        FlexDataNode dataNode = getDataNode();
        IBreakthroughConfig.IStage.Companion.getClass();
        return ((Long) dataNode.get(C0AW8.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBreakthroughConfig_IStageFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBreakthroughConfig.IStage.Companion.getClass();
        dataNode.initWith(reader, C0AW8.LJ);
    }
}
