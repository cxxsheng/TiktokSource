package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AUZ;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerUpdateUserContentFlexImpl extends FlexModelBase<ILinkerUpdateUserContent> implements ILinkerUpdateUserContent, C07WH {
    public final String extra;
    public final String fromUid;
    public final List<IAnchorLinkUser> linkUsers;
    public final Map<Long, IRoomLinkerContent> linkerContentMap;
    public final String toUid;
    public final Map<String, String> updateInfo;
    public final long version;

    public ILinkerUpdateUserContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerUpdateUserContent.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerUpdateUserContent
    public String getExtra() {
        FlexDataNode dataNode = getDataNode();
        ILinkerUpdateUserContent.Companion.getClass();
        return (String) dataNode.get(C0AUZ.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerUpdateUserContent
    public String getFromUid() {
        FlexDataNode dataNode = getDataNode();
        ILinkerUpdateUserContent.Companion.getClass();
        Long l = (Long) dataNode.get(C0AUZ.LJI, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerUpdateUserContent
    public List<IAnchorLinkUser> getLinkUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkerUpdateUserContent.Companion.getClass();
        return (List) dataNode.get(C0AUZ.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerUpdateUserContent
    public Map<Long, IRoomLinkerContent> getLinkerContentMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ILinkerUpdateUserContent.Companion.getClass();
        Map<Long, IRoomLinkerContent> map = (Map) dataNode.get(C0AUZ.LIZLLL, linkedHashMap);
        if (map == null) {
            return null;
        }
        return map;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerUpdateUserContent
    public String getToUid() {
        FlexDataNode dataNode = getDataNode();
        ILinkerUpdateUserContent.Companion.getClass();
        Long l = (Long) dataNode.get(C0AUZ.LJII, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerUpdateUserContent
    public Map<String, String> getUpdateInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ILinkerUpdateUserContent.Companion.getClass();
        return (Map) dataNode.get(C0AUZ.LIZJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerUpdateUserContent
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        ILinkerUpdateUserContent.Companion.getClass();
        return ((Long) dataNode.get(C0AUZ.LJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerUpdateUserContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkerUpdateUserContent.Companion.getClass();
        dataNode.initWith(reader, C0AUZ.LJIIIIZZ);
    }
}
