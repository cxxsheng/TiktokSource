package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AX0;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IEffectInfoFlexImpl extends FlexModelBase<IEffectInfo> implements IEffectInfo, C07WH {
    public final IImageModel barAuraIcon;
    public NullableCachedModelProperty<IImageModel> barAuraIconDelegate;
    public final IImageModel barIcon;
    public NullableCachedModelProperty<IImageModel> barIconDelegate;
    public final IImageModel barMinIcon;
    public NullableCachedModelProperty<IImageModel> barMinIconDelegate;
    public String effectName;
    public final IBaseUser effectSender;
    public CachedModelProperty<IBaseUser> effectSenderDelegate;
    public final int effectSource;
    public final int effectType;
    public final long endTime;
    public final long insertTime;
    public final long startTime;

    @Override // com.bytedance.android.livesdk.link.model.IEffectInfo, X.C0AX1
    public IImageModel getBarAuraIcon() {
        return this.barAuraIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IEffectInfo, X.C0AX1
    public IImageModel getBarIcon() {
        return this.barIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IEffectInfo, X.C0AX1
    public IImageModel getBarMinIcon() {
        return this.barMinIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IEffectInfo
    public IBaseUser getEffectSender() {
        return this.effectSenderDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IEffectInfo, X.C0AX1
    public String getEffectName() {
        FlexDataNode dataNode = getDataNode();
        IEffectInfo.Companion.getClass();
        return (String) dataNode.get(C0AX0.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IEffectInfo, X.C0AX1
    public int getEffectSource() {
        FlexDataNode dataNode = getDataNode();
        IEffectInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AX0.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IEffectInfo, X.C0AX1
    public int getEffectType() {
        FlexDataNode dataNode = getDataNode();
        IEffectInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AX0.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IEffectInfo, X.C0AX1
    public long getEndTime() {
        FlexDataNode dataNode = getDataNode();
        IEffectInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AX0.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IEffectInfo
    public long getInsertTime() {
        FlexDataNode dataNode = getDataNode();
        IEffectInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AX0.LJIIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IEffectInfo, X.C0AX1
    public long getStartTime() {
        FlexDataNode dataNode = getDataNode();
        IEffectInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AX0.LJIIIIZZ, 0L)).longValue();
    }

    public IEffectInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IEffectInfo.class));
        IEffectInfo.Companion.getClass();
        this.barIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX0.LJ, null);
        this.barMinIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX0.LJFF, null);
        this.barAuraIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX0.LJI, null);
        this.effectSenderDelegate = new CachedModelProperty<>(getDataNode(), C0AX0.LJII, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IEffectInfo
    public String getString() {
        String str;
        String str2;
        List<String> urls;
        List<String> urls2;
        List<String> urls3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effectType = ");
        sb.append(getEffectType());
        sb.append(", effectSource = ");
        sb.append(getEffectSource());
        sb.append(", effectName = ");
        sb.append(getEffectName());
        sb.append(", barIcon = ");
        IImageModel barIcon = getBarIcon();
        String str3 = null;
        if (barIcon != null && (urls3 = barIcon.getUrls()) != null) {
            str = urls3.get(0);
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", barMinIcon = ");
        IImageModel barMinIcon = getBarMinIcon();
        if (barMinIcon != null && (urls2 = barMinIcon.getUrls()) != null) {
            str2 = urls2.get(0);
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(", barAuraIcon = ");
        IImageModel barAuraIcon = getBarAuraIcon();
        if (barAuraIcon != null && (urls = barAuraIcon.getUrls()) != null) {
            str3 = urls.get(0);
        }
        sb.append(str3);
        sb.append(", startTime = ");
        sb.append(getStartTime());
        sb.append(", endTime = ");
        sb.append(getEndTime());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.link.model.IEffectInfo
    public void setEffectName(String str) {
        FlexDataNode dataNode = getDataNode();
        IEffectInfo.Companion.getClass();
        dataNode.set(C0AX0.LIZLLL, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IEffectInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IEffectInfo.Companion.getClass();
        this.barIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX0.LJ, null);
        this.barMinIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX0.LJFF, null);
        this.barAuraIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX0.LJI, null);
        this.effectSenderDelegate = new CachedModelProperty<>(getDataNode(), C0AX0.LJII, null);
        getDataNode().initWith(reader, C0AX0.LJIIJJI);
    }
}
