package X;

import com.GlobalProxyLancet;
import com.bytedance.android.annie.service.protobuf.IExternalProtobufDecoder;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.profit.dress.IDressModelWrapper;
import com.bytedance.android.live.profit.dress.IDressService;
import com.bytedance.android.livedress.impl.jsb.GetDressInfoResultModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.17au, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21100117au extends C17NC<InterfaceC21100517ay, GetDressInfoResultModel> {
    public final IDressService a;

    @Override // X.C17NC, com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // X.C17NC
    public final C21247817yj LJIIIIZZ() {
        InterfaceC21100517ay.LLJ.getClass();
        return C21100317aw.LJI;
    }

    public final String LJIIJJI() {
        IRoom iRoomK6;
        String idStr;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1636430sZq interfaceC1636430sZq = (InterfaceC1636430sZq) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1636450sZs.class);
        if (interfaceC1636430sZq == null || (iRoomK6 = interfaceC1636430sZq.k6()) == null || (idStr = iRoomK6.getIdStr()) == null) {
            return "0";
        }
        return idStr;
    }

    public C21100117au(IDressService dressService) {
        Intrinsics.checkNotNullParameter(dressService, "dressService");
        this.a = dressService;
    }

    public final void LJIIJ(String str) {
        InterfaceC21248317yo interfaceC21248317yoLIZLLL = C21248617yr.LIZLLL(GetDressInfoResultModel.class);
        GetDressInfoResultModel getDressInfoResultModel = (GetDressInfoResultModel) interfaceC21248317yoLIZLLL;
        getDressInfoResultModel.setCode(GetDressInfoResultModel.Code.Failed.getValue());
        getDressInfoResultModel.setMsg(str);
        finishWithResult(interfaceC21248317yoLIZLLL);
    }

    public final void LJIIL(JsonObject jsonObject, String str) {
        Object objCreateFailure;
        try {
            InterfaceC21248317yo interfaceC21248317yoLIZLLL = C21248617yr.LIZLLL(GetDressInfoResultModel.class);
            GetDressInfoResultModel getDressInfoResultModel = (GetDressInfoResultModel) interfaceC21248317yoLIZLLL;
            getDressInfoResultModel.setCode(GetDressInfoResultModel.Code.Success.getValue());
            InterfaceC21248317yo interfaceC21248317yoLIZLLL2 = C21248617yr.LIZLLL(InterfaceC21100617az.class);
            InterfaceC21100617az interfaceC21100617az = (InterfaceC21100617az) interfaceC21248317yoLIZLLL2;
            if (jsonObject == null) {
                jsonObject = new JsonObject();
            }
            interfaceC21100617az.setDressInfo(jsonObject);
            if (str == null) {
                str = "";
            }
            interfaceC21100617az.setDressInfoString(str);
            getDressInfoResultModel.setData((InterfaceC21100617az) interfaceC21248317yoLIZLLL2);
            objCreateFailure = (GetDressInfoResultModel) interfaceC21248317yoLIZLLL;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv121.im.js.get117", "suc1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            C21223317um.LIZIZ("GetDressInfoMethod", "failed", Result.m1869exceptionOrNullimpl(objCreateFailure));
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        finishWithResult(objCreateFailure);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.bytedance.android.live.profit.dress.IDressModelWrapper] */
    @Override // X.C17NC
    public final void LJIIIZ(InterfaceC21248317yo interfaceC21248317yo, CallContext callContext) {
        byte[] pbBytes;
        Object objCreateFailure;
        C11HL c11hl;
        final InterfaceC21100517ay params = (InterfaceC21100517ay) interfaceC21248317yo;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        String dressId = params.getDressId();
        String definition = params.getDefinition();
        String typeName = params.getDefinitionName();
        if (dressId != null && !StringsKt__StringsKt.isBlank(dressId)) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? dressModelRaw = this.a.getDressModelRaw(dressId, 0, "jsb::GetDressConfigMethod");
            objectRef.element = dressModelRaw;
            if (dressModelRaw == 0) {
                int autoFetch = params.getAutoFetch();
                if (autoFetch == 1) {
                    this.a.fetchDressById(dressId, LJIIJJI(), new InterfaceC21096517aK() { // from class: X.17ax
                        @Override // X.InterfaceC21096517aK
                        public final void LIZIZ(String str) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fetchDressById ");
                            sb.append(str);
                            sb.append(" success. autoFetch ");
                            sb.append(params.getAutoFetch());
                            sb.append(", dressId ");
                            sb.append(str);
                            C21223317um.LIZLLL("GetDressInfoMethod", StringBuilderCache.release(sb));
                        }

                        @Override // X.InterfaceC21096517aK
                        public final void LIZ(int i, String str, String version, String str2) {
                            Intrinsics.checkNotNullParameter(version, "version");
                        }
                    });
                    LJIIJ("dress model not found, but trigger fetch");
                    return;
                } else if (autoFetch == 2) {
                    this.a.getDressData(dressId, 0, LJIIJJI(), "GetDressInfoMethod", new InterfaceC21096517aK() { // from class: X.17av
                        /* JADX WARN: Type inference failed for: r0v7, types: [T, com.bytedance.android.live.profit.dress.IDressModelWrapper] */
                        @Override // X.InterfaceC21096517aK
                        public final void LIZIZ(String str) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fetchDressById ");
                            sb.append(str);
                            sb.append(" success. autoFetch ");
                            sb.append(params.getAutoFetch());
                            C21223317um.LIZLLL("GetDressInfoMethod", StringBuilderCache.release(sb));
                            if (str == null) {
                                this.LJIIJ("dress model not found, fetch dressId null");
                                return;
                            }
                            objectRef.element = this.a.getDressModelRaw(str, 33, "GetDressInfoMethod");
                            IDressModelWrapper iDressModelWrapper = objectRef.element;
                            if (iDressModelWrapper == null) {
                                this.LJIIJ("dress model not found, fetch model null");
                                return;
                            }
                            C21100117au c21100117au = this;
                            JsonElement jsonTree = GsonProtectorUtils.toJsonTree(Json.getGson(), iDressModelWrapper);
                            Intrinsics.checkNotNullExpressionValue(jsonTree, "gson.toJsonTree(obj)");
                            Intrinsics.checkNotNull(jsonTree, "null cannot be cast to non-null type com.google.gson.JsonObject");
                            c21100117au.LJIIL((JsonObject) jsonTree, null);
                        }

                        @Override // X.InterfaceC21096517aK
                        public final void LIZ(int i, String str, String version, String str2) {
                            Intrinsics.checkNotNullParameter(version, "version");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fetchDressById ");
                            sb.append(str);
                            sb.append(" failed. autoFetch ");
                            sb.append(params.getAutoFetch());
                            C21223317um.LIZLLL("GetDressInfoMethod", StringBuilderCache.release(sb));
                            this.LJIIJ("dress model not found, fetch model failed");
                        }
                    });
                    return;
                } else if (autoFetch == 0) {
                    LJIIJ("dress model not found");
                    return;
                } else {
                    LJIIJ("dress model not found");
                    return;
                }
            }
            String jsonString = dressModelRaw.getJsonString();
            IDressModelWrapper iDressModelWrapper = (IDressModelWrapper) objectRef.element;
            if (iDressModelWrapper != null) {
                pbBytes = iDressModelWrapper.getPbBytes();
            } else {
                pbBytes = null;
            }
            if (definition != null && !StringsKt__StringsKt.isBlank(definition) && typeName != null && !StringsKt__StringsKt.isBlank(typeName)) {
                if (pbBytes != null) {
                    C1431270nEw.LIZ.getClass();
                    Intrinsics.checkNotNullParameter(definition, "definition");
                    Intrinsics.checkNotNullParameter(typeName, "typeName");
                    try {
                        objCreateFailure = (JsonObject) GsonHelper.get().fromJson(definition, JsonObject.class);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.liv121.im.pbd", "decpbwdef3", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("definition parse failed: ");
                        sb.append(thM1869exceptionOrNullimpl);
                        c11hl = new C11HL(StringBuilderCache.release(sb));
                    } else {
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        JsonObject jsonObject = (JsonObject) objCreateFailure;
                        if (jsonObject == null) {
                            c11hl = new C11HL("definition parse failed");
                        } else {
                            IExternalProtobufDecoder iExternalProtobufDecoderLJJJJLI = ((InterfaceC672020QHl) C1431270nEw.LIZIZ.getValue()).LJJJJLI(jsonObject);
                            if (iExternalProtobufDecoderLJJJJLI != null && iExternalProtobufDecoderLJJJJLI.LIZ(typeName, null)) {
                                c11hl = new C11HL(true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(iExternalProtobufDecoderLJJJJLI.LIZIZ(typeName, pbBytes)), null);
                            } else {
                                c11hl = new C11HL("invalid definition or cannot decode " + typeName);
                            }
                        }
                    }
                    if (c11hl.LIZ) {
                        LJIIL(null, c11hl.LIZIZ);
                        return;
                    }
                    String str = c11hl.LIZJ;
                    if (str == null) {
                        str = "decode pb failed";
                    }
                    LJIIJ(str);
                    return;
                }
                if (jsonString != null) {
                    LJIIL(null, jsonString);
                    return;
                } else {
                    LJIIJ("raw data not found");
                    return;
                }
            }
            JsonElement jsonTree = GsonProtectorUtils.toJsonTree(Json.getGson(), objectRef.element);
            Intrinsics.checkNotNullExpressionValue(jsonTree, "gson.toJsonTree(obj)");
            Intrinsics.checkNotNull(jsonTree, "null cannot be cast to non-null type com.google.gson.JsonObject");
            LJIIL((JsonObject) jsonTree, null);
            return;
        }
        LJIIJ("dressId is invalid");
    }
}
