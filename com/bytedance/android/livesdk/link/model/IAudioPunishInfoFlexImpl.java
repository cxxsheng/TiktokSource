package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2500709kI;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAudioPunishInfoFlexImpl extends FlexModelBase<IAudioPunishInfo> implements IAudioPunishInfo, C07WH {
    public final String content;
    public final List<String> punishedLinkmicIdStrList;
    public final long remainSeconds;
    public final String schemaUrl;
    public final String userId;

    public IAudioPunishInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAudioPunishInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAudioPunishInfo
    public String getContent() {
        FlexDataNode dataNode = getDataNode();
        IAudioPunishInfo.Companion.getClass();
        return (String) dataNode.get(C2500709kI.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAudioPunishInfo
    public List<String> getPunishedLinkmicIdStrList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IAudioPunishInfo.Companion.getClass();
        return (List) dataNode.get(C2500709kI.LJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAudioPunishInfo
    public long getRemainSeconds() {
        FlexDataNode dataNode = getDataNode();
        IAudioPunishInfo.Companion.getClass();
        return ((Long) dataNode.get(C2500709kI.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAudioPunishInfo
    public String getSchemaUrl() {
        FlexDataNode dataNode = getDataNode();
        IAudioPunishInfo.Companion.getClass();
        return (String) dataNode.get(C2500709kI.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAudioPunishInfo
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        IAudioPunishInfo.Companion.getClass();
        Long l = (Long) dataNode.get(C2500709kI.LJFF, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAudioPunishInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IAudioPunishInfo.Companion.getClass();
        dataNode.initWith(reader, C2500709kI.LJI);
    }
}
