package com.bytedance.android.ec.model.hybrid;

import android.content.Context;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IECBridgeMethod {

    public interface ICallback {
        void onComplete(JSONObject jSONObject);

        void onError(int i, String str);

        void onError(int i, String str, JSONObject jSONObject);
    }

    public interface IEventSender {
        void sendEvent(String str, JSONObject jSONObject);
    }

    Access getAccess();

    String getName();

    void handle(Context context, JSONObject jSONObject, ICallback iCallback, IEventSender iEventSender, Object obj);

    void release();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Access {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Access[] $VALUES;
        public static final Access PRIVATE;
        public static final Access PROTECT;
        public static final Access PUBLIC;

        public static EnumEntries<Access> getEntries() {
            return $ENTRIES;
        }

        public static Access[] values() {
            return (Access[]) $VALUES.clone();
        }

        static {
            Access access = new Access("PUBLIC", 0);
            PUBLIC = access;
            Access access2 = new Access("PRIVATE", 1);
            PRIVATE = access2;
            Access access3 = new Access("PROTECT", 2);
            PROTECT = access3;
            Access[] accessArr = {access, access2, access3};
            $VALUES = accessArr;
            $ENTRIES = EnumEntriesKt.enumEntries(accessArr);
        }

        public static Access valueOf(String str) {
            return (Access) Enum.valueOf(Access.class, str);
        }

        public Access(String str, int i) {
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ void handle$default(IECBridgeMethod iECBridgeMethod, Context context, JSONObject jSONObject, ICallback iCallback, IEventSender iEventSender, Object obj, int i, Object obj2) {
            if (obj2 == null) {
                if ((i & 16) != 0) {
                    obj = null;
                }
                iECBridgeMethod.handle(context, jSONObject, iCallback, iEventSender, obj);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handle");
        }
    }
}
