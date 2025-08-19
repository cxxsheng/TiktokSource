package com.bytedance.android.livesdk.link.model;

import X.C21248617yr;
import X.C268230AWk;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.JvmStatic;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleAttachedInfo extends FlexModel<IBattleAttachedInfo> {
    public static final C268230AWk Companion = C268230AWk.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getStrategyLogId();

    String getTraceID();

    void setStrategyLogId(String str);

    void setTraceID(String str);

    /* renamed from: com.bytedance.android.livesdk.link.model.IBattleAttachedInfo$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            C268230AWk c268230AWk = IBattleAttachedInfo.Companion;
        }

        @JvmStatic
        public static IBattleAttachedInfo obtain(String str) {
            IBattleAttachedInfo.Companion.getClass();
            IBattleAttachedInfo iBattleAttachedInfo = (IBattleAttachedInfo) ((FlexModel) C21248617yr.LIZLLL(IBattleAttachedInfo.class));
            iBattleAttachedInfo.setTraceID(str);
            return iBattleAttachedInfo;
        }
    }
}
