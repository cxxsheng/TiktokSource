package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711890uXY extends C1711820uXR implements InterfaceC1711900uXZ {
    public boolean LIZLLL;

    @Override // X.C1711820uXR, X.InterfaceC1727300uwP
    public final List<InterfaceC1727360uwV> LIZ() {
        List<InterfaceC1727360uwV> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LIZ());
        final String str = this.LIZ;
        final SessionInfo sessionInfo = this.LIZIZ;
        final Boolean boolValueOf = Boolean.valueOf(this.LIZLLL);
        mutableList.add(0, new AbstractC1727340uwT(str, sessionInfo, boolValueOf) { // from class: X.0uXa
            public final String LIZ;
            public final SessionInfo LIZIZ;
            public final Boolean LIZJ;

            @Override // X.AbstractC1727340uwT
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (Intrinsics.areEqual(this.LIZJ, Boolean.TRUE)) {
                    SessionInfo sessionInfo2 = this.LIZIZ;
                    if (sessionInfo2 != null) {
                        linkedHashMap.put("enter_from", C574780MZl.LIZ(sessionInfo2));
                    } else {
                        SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(this.LIZ);
                        if (sessionInfoLJJIJ != null) {
                            linkedHashMap.put("enter_from", C574780MZl.LIZ(sessionInfoLJJIJ));
                        }
                    }
                }
                SessionInfo sessionInfo3 = this.LIZIZ;
                String str2 = ProfileManager.VERSION;
                String str3 = "";
                if (sessionInfo3 != null) {
                    String sessionPageId = sessionInfo3.getSessionPageId();
                    if (sessionPageId != null) {
                        str3 = sessionPageId;
                    }
                    linkedHashMap.put("enter_chat_id", str3);
                    if (!this.LIZIZ.getFromHalfScreen()) {
                        str2 = "0 ";
                    }
                    linkedHashMap.put("is_half", str2);
                    return linkedHashMap;
                }
                SessionInfo sessionInfoLJJIJ2 = C1854550yFe.LJJIJ(this.LIZ);
                if (sessionInfoLJJIJ2 == null) {
                    return linkedHashMap;
                }
                String sessionPageId2 = sessionInfoLJJIJ2.getSessionPageId();
                if (sessionPageId2 != null) {
                    str3 = sessionPageId2;
                }
                linkedHashMap.put("enter_chat_id", str3);
                if (!sessionInfoLJJIJ2.getFromHalfScreen()) {
                    str2 = "0 ";
                }
                linkedHashMap.put("is_half", str2);
                return linkedHashMap;
            }

            {
                Intrinsics.checkNotNullParameter(str, "cid");
                this.LIZ = str;
                this.LIZIZ = sessionInfo;
                this.LIZJ = boolValueOf;
            }
        });
        return mutableList;
    }

    @Override // X.C1711820uXR, X.InterfaceC1727300uwP
    public final List<String> LIZIZ() {
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZJ);
        mutableList.add("enter_chat_id");
        mutableList.add("is_half");
        return mutableList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1711890uXY(String cid) {
        super(cid);
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.LIZLLL = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1711890uXY(SessionInfo sessionInfo) {
        super(sessionInfo);
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZLLL = true;
    }
}
