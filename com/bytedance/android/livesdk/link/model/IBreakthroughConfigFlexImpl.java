package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AW7;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.link.model.IBreakthroughConfig;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBreakthroughConfigFlexImpl extends FlexModelBase<IBreakthroughConfig> implements IBreakthroughConfig, C07WH {
    public final long highScoreThreshold;
    public final IImageModel mvpImage;
    public NullableCachedModelProperty<IImageModel> mvpImageDelegate;
    public final List<IBreakthroughConfig.IStage> stages;

    @Override // com.bytedance.android.livesdk.link.model.IBreakthroughConfig
    public IImageModel getMvpImage() {
        return this.mvpImageDelegate.getValue();
    }

    public IBreakthroughConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBreakthroughConfig.class));
        IBreakthroughConfig.Companion.getClass();
        this.mvpImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW7.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBreakthroughConfig
    public long getHighScoreThreshold() {
        FlexDataNode dataNode = getDataNode();
        IBreakthroughConfig.Companion.getClass();
        return ((Long) dataNode.get(C0AW7.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBreakthroughConfig
    public List<IBreakthroughConfig.IStage> getStages() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBreakthroughConfig.Companion.getClass();
        return (List) dataNode.get(C0AW7.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBreakthroughConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBreakthroughConfig.Companion.getClass();
        this.mvpImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW7.LIZJ, null);
        getDataNode().initWith(reader, C0AW7.LJ);
    }
}
