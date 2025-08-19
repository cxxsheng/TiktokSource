package X;

import com.bytedance.bpea.checker.fact.PermissionStatement;
import com.bytedance.bpea.checker.fact.StatementConverter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iJ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241600iJ1 implements StatementConverter<PermissionStatement>, InterfaceC1241650iJ6<Object> {
    @Override // com.bytedance.bpea.checker.fact.StatementConverter, X.InterfaceC1241650iJ6
    public final Object convert(JsonObject jsonObject) {
        try {
            Object objFromJson = new Gson().fromJson((JsonElement) jsonObject, (Class<Object>) PermissionStatement.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (PermissionStatement) objFromJson;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.BPEATask$Companion$addCertStatementConverts$1", "con1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return new PermissionStatement(new String[0]);
        }
    }
}
