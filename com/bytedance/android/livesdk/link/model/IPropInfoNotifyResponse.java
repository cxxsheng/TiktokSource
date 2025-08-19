package com.bytedance.android.livesdk.link.model;

import X.C0AUH;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IPropInfoNotifyResponse extends FlexModel<IPropInfoNotifyResponse> {
    public static final C0AUH Companion = C0AUH.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean isNotify();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RequestPropCardNotifyType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RequestPropCardNotifyType[] $VALUES;
        public static final RequestPropCardNotifyType TypeAvailable;
        public static final RequestPropCardNotifyType TypeExpired;
        public static final RequestPropCardNotifyType TypeUnknown;

        public static EnumEntries<RequestPropCardNotifyType> getEntries() {
            return $ENTRIES;
        }

        public static RequestPropCardNotifyType[] values() {
            return (RequestPropCardNotifyType[]) $VALUES.clone();
        }

        static {
            RequestPropCardNotifyType requestPropCardNotifyType = new RequestPropCardNotifyType("TypeUnknown", 0);
            TypeUnknown = requestPropCardNotifyType;
            RequestPropCardNotifyType requestPropCardNotifyType2 = new RequestPropCardNotifyType("TypeAvailable", 1);
            TypeAvailable = requestPropCardNotifyType2;
            RequestPropCardNotifyType requestPropCardNotifyType3 = new RequestPropCardNotifyType("TypeExpired", 2);
            TypeExpired = requestPropCardNotifyType3;
            RequestPropCardNotifyType[] requestPropCardNotifyTypeArr = {requestPropCardNotifyType, requestPropCardNotifyType2, requestPropCardNotifyType3};
            $VALUES = requestPropCardNotifyTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(requestPropCardNotifyTypeArr);
        }

        public static RequestPropCardNotifyType valueOf(String str) {
            return (RequestPropCardNotifyType) Enum.valueOf(RequestPropCardNotifyType.class, str);
        }

        public RequestPropCardNotifyType(String str, int i) {
        }
    }
}
