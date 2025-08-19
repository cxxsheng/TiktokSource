package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0C7R, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C7R {
    public static final C0C7R LIZ = new C0C7R();
    public static final Map<String, InterfaceC466801l1> LIZIZ;

    static {
        Map<String, InterfaceC466801l1> mapMapOf;
        if (C0C6S.LIZLLL()) {
            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("storage", new InterfaceC466801l1() { // from class: X.0B7y
                @Override // X.InterfaceC466801l1
                public final JsonObject LIZ(DataCenter dataCenter, List params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    JsonObject jsonObject = new JsonObject();
                    Iterator it = params.iterator();
                    while (it.hasNext()) {
                        String key = (String) it.next();
                        Intrinsics.checkNotNullParameter(key, "key");
                        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C1621630sBy.LJI(), "js_kv_methods_20191113", 0);
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.addProperty(key, sharedPreferences.getString(key, ""));
                        jsonObject.add(key, jsonObject2);
                    }
                    return jsonObject;
                }
            }), TuplesKt.to("setting", new InterfaceC466801l1() { // from class: X.01l0
                @Override // X.InterfaceC466801l1
                public final JsonObject LIZ(DataCenter dataCenter, List params) {
                    JsonElement jsonTree;
                    Intrinsics.checkNotNullParameter(params, "params");
                    JsonObject jsonObject = new JsonObject();
                    Iterator it = params.iterator();
                    while (it.hasNext()) {
                        String key = (String) it.next();
                        Intrinsics.checkNotNullParameter(key, "key");
                        Gson gson = C937190aO2.LIZ;
                        Object objLIZLLL = C937180aO1.LIZLLL(key);
                        if (objLIZLLL != null) {
                            if (objLIZLLL instanceof JSONObject) {
                                jsonTree = GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) objLIZLLL), Object.class));
                            } else if (objLIZLLL instanceof JSONArray) {
                                jsonTree = GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, ((JSONArray) objLIZLLL).toString(), new TypeToken<List<? extends Object>>() { // from class: X.01jk
                                }.getType()));
                            } else if (objLIZLLL instanceof Boolean) {
                                if (((Boolean) objLIZLLL).booleanValue()) {
                                    jsonTree = GsonProtectorUtils.toJsonTree(gson, 1);
                                } else {
                                    jsonTree = GsonProtectorUtils.toJsonTree(gson, 0);
                                }
                            } else {
                                jsonTree = GsonProtectorUtils.toJsonTree(gson, objLIZLLL);
                            }
                        } else {
                            jsonTree = null;
                        }
                        jsonObject.add(key, jsonTree);
                    }
                    return jsonObject;
                }
            }), TuplesKt.to("current_user", new InterfaceC466801l1() { // from class: X.0BAQ
                @Override // X.InterfaceC466801l1
                public final JsonObject LIZ(DataCenter dataCenter, List params) {
                    JsonObject asJsonObject;
                    Intrinsics.checkNotNullParameter(params, "params");
                    try {
                        asJsonObject = C937190aO2.LIZ.toJsonTree(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser()).getAsJsonObject();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.dyn.ann1.ini14", "cuva", "java/lang/Throwable", ProfileManager.VERSION);
                        ALogger.e("CurrentUserState", "user to jsonObject error, error: " + th);
                    }
                    if (asJsonObject == null) {
                        return new JsonObject();
                    }
                    return asJsonObject;
                }
            }), TuplesKt.to("linkmic", new InterfaceC466801l1() { // from class: X.0C7O
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC466801l1
                public final JsonObject LIZ(DataCenter dataCenter, List params) {
                    int i;
                    String str;
                    String str2;
                    Integer num;
                    Intrinsics.checkNotNullParameter(params, "params");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("link_audience_state", (Number) C0C7H.LJIIJ().LIZIZ);
                    boolean zIsRecording = ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).isRecording();
                    int i2 = 1;
                    int iIntValue = 0;
                    if (zIsRecording) {
                        i = 1;
                    } else if (!zIsRecording) {
                        i = 0;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    jsonObject.addProperty("is_recording", Integer.valueOf(i));
                    C0C3O multiDataHolderExternal = ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal();
                    jsonObject.addProperty("channel_id", Long.valueOf(multiDataHolderExternal.getChannelId()));
                    jsonObject.addProperty("pk_id", Long.valueOf(multiDataHolderExternal.LJJJJLL()));
                    jsonObject.addProperty("pk_time", Long.valueOf(multiDataHolderExternal.getDuration()));
                    jsonObject.addProperty("right_user_id", multiDataHolderExternal.LJJJJZ());
                    jsonObject.addProperty("match_type", Integer.valueOf(multiDataHolderExternal.getMatchType()));
                    Number number = null;
                    jsonObject.addProperty("invitee_list", UserListInviteType.LIZ(multiDataHolderExternal.getInviteType(), null));
                    jsonObject.addProperty("connection_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkConnectionType());
                    boolean zLJIIL = C309430Bxq.LJIIL();
                    if (dataCenter != null) {
                        number = (Number) dataCenter.get("data_link_state", (String) 0);
                    }
                    jsonObject.addProperty("link_mode", number);
                    jsonObject.addProperty(Scene.SCENE_SERVICE, Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()));
                    jsonObject.addProperty("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
                    jsonObject.addProperty("self_in_video_talk", Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJIIIZ(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), zLJIIL) ? 1 : 0));
                    Integer num2 = (Integer) C0C7H.LJIIJ().LIZIZ;
                    if (num2 != null && num2.intValue() == 0) {
                        i2 = 0;
                    }
                    jsonObject.addProperty("is_ktv_guest", Integer.valueOf(i2));
                    PluginProperty<Boolean> pluginProperty = C0C07.LLJJJIL;
                    boolean zBooleanValue = pluginProperty.LIZ().booleanValue();
                    String str3 = ProfileManager.VERSION;
                    if (!zBooleanValue) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    jsonObject.addProperty("video_talk_admin_operate", str);
                    if (!pluginProperty.LIZ().booleanValue()) {
                        str2 = "0";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    jsonObject.addProperty("audio_chat_admin_operate", str2);
                    if (!pluginProperty.LIZ().booleanValue()) {
                        str3 = "0";
                    }
                    jsonObject.addProperty("intimate_chat_admin_operate", str3);
                    if (new SSettingKey<Boolean>() { // from class: X.0C7P
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue().booleanValue()) {
                        if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
                            iIntValue = num.intValue();
                        }
                        if (C270180Abd.LIZ(iIntValue, 32) || C270180Abd.LIZ(iIntValue, 8) || C270180Abd.LIZ(iIntValue, 2)) {
                            jsonObject.addProperty("is_support_pk", (Number) 0);
                        }
                    }
                    return jsonObject;
                }
            }));
        } else {
            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("storage", new InterfaceC466801l1() { // from class: X.0B7y
                @Override // X.InterfaceC466801l1
                public final JsonObject LIZ(DataCenter dataCenter, List params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    JsonObject jsonObject = new JsonObject();
                    Iterator it = params.iterator();
                    while (it.hasNext()) {
                        String key = (String) it.next();
                        Intrinsics.checkNotNullParameter(key, "key");
                        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C1621630sBy.LJI(), "js_kv_methods_20191113", 0);
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.addProperty(key, sharedPreferences.getString(key, ""));
                        jsonObject.add(key, jsonObject2);
                    }
                    return jsonObject;
                }
            }), TuplesKt.to("setting", new InterfaceC466801l1() { // from class: X.01l0
                @Override // X.InterfaceC466801l1
                public final JsonObject LIZ(DataCenter dataCenter, List params) {
                    JsonElement jsonTree;
                    Intrinsics.checkNotNullParameter(params, "params");
                    JsonObject jsonObject = new JsonObject();
                    Iterator it = params.iterator();
                    while (it.hasNext()) {
                        String key = (String) it.next();
                        Intrinsics.checkNotNullParameter(key, "key");
                        Gson gson = C937190aO2.LIZ;
                        Object objLIZLLL = C937180aO1.LIZLLL(key);
                        if (objLIZLLL != null) {
                            if (objLIZLLL instanceof JSONObject) {
                                jsonTree = GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) objLIZLLL), Object.class));
                            } else if (objLIZLLL instanceof JSONArray) {
                                jsonTree = GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, ((JSONArray) objLIZLLL).toString(), new TypeToken<List<? extends Object>>() { // from class: X.01jk
                                }.getType()));
                            } else if (objLIZLLL instanceof Boolean) {
                                if (((Boolean) objLIZLLL).booleanValue()) {
                                    jsonTree = GsonProtectorUtils.toJsonTree(gson, 1);
                                } else {
                                    jsonTree = GsonProtectorUtils.toJsonTree(gson, 0);
                                }
                            } else {
                                jsonTree = GsonProtectorUtils.toJsonTree(gson, objLIZLLL);
                            }
                        } else {
                            jsonTree = null;
                        }
                        jsonObject.add(key, jsonTree);
                    }
                    return jsonObject;
                }
            }), TuplesKt.to("current_user", new InterfaceC466801l1() { // from class: X.0BAQ
                @Override // X.InterfaceC466801l1
                public final JsonObject LIZ(DataCenter dataCenter, List params) {
                    JsonObject asJsonObject;
                    Intrinsics.checkNotNullParameter(params, "params");
                    try {
                        asJsonObject = C937190aO2.LIZ.toJsonTree(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser()).getAsJsonObject();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.dyn.ann1.ini14", "cuva", "java/lang/Throwable", ProfileManager.VERSION);
                        ALogger.e("CurrentUserState", "user to jsonObject error, error: " + th);
                    }
                    if (asJsonObject == null) {
                        return new JsonObject();
                    }
                    return asJsonObject;
                }
            }), TuplesKt.to("current_room", new InterfaceC466801l1() { // from class: X.0BAR
                @Override // X.InterfaceC466801l1
                public final JsonObject LIZ(DataCenter dataCenter, List params) {
                    JsonObject asJsonObject;
                    Intrinsics.checkNotNullParameter(params, "params");
                    try {
                        asJsonObject = C937190aO2.LIZ.toJsonTree(C309430Bxq.LIZLLL()).getAsJsonObject();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.dyn.ann1.ini11", "cuva", "java/lang/Throwable", ProfileManager.VERSION);
                        ALogger.e("CurrentRoomState", "room to jsonObject error, error: " + th);
                    }
                    if (asJsonObject == null) {
                        return new JsonObject();
                    }
                    return asJsonObject;
                }
            }), TuplesKt.to("linkmic", new InterfaceC466801l1() { // from class: X.0C7O
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC466801l1
                public final JsonObject LIZ(DataCenter dataCenter, List params) {
                    int i;
                    String str;
                    String str2;
                    Integer num;
                    Intrinsics.checkNotNullParameter(params, "params");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("link_audience_state", (Number) C0C7H.LJIIJ().LIZIZ);
                    boolean zIsRecording = ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).isRecording();
                    int i2 = 1;
                    int iIntValue = 0;
                    if (zIsRecording) {
                        i = 1;
                    } else if (!zIsRecording) {
                        i = 0;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    jsonObject.addProperty("is_recording", Integer.valueOf(i));
                    C0C3O multiDataHolderExternal = ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal();
                    jsonObject.addProperty("channel_id", Long.valueOf(multiDataHolderExternal.getChannelId()));
                    jsonObject.addProperty("pk_id", Long.valueOf(multiDataHolderExternal.LJJJJLL()));
                    jsonObject.addProperty("pk_time", Long.valueOf(multiDataHolderExternal.getDuration()));
                    jsonObject.addProperty("right_user_id", multiDataHolderExternal.LJJJJZ());
                    jsonObject.addProperty("match_type", Integer.valueOf(multiDataHolderExternal.getMatchType()));
                    Number number = null;
                    jsonObject.addProperty("invitee_list", UserListInviteType.LIZ(multiDataHolderExternal.getInviteType(), null));
                    jsonObject.addProperty("connection_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkConnectionType());
                    boolean zLJIIL = C309430Bxq.LJIIL();
                    if (dataCenter != null) {
                        number = (Number) dataCenter.get("data_link_state", (String) 0);
                    }
                    jsonObject.addProperty("link_mode", number);
                    jsonObject.addProperty(Scene.SCENE_SERVICE, Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()));
                    jsonObject.addProperty("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
                    jsonObject.addProperty("self_in_video_talk", Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJIIIZ(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), zLJIIL) ? 1 : 0));
                    Integer num2 = (Integer) C0C7H.LJIIJ().LIZIZ;
                    if (num2 != null && num2.intValue() == 0) {
                        i2 = 0;
                    }
                    jsonObject.addProperty("is_ktv_guest", Integer.valueOf(i2));
                    PluginProperty<Boolean> pluginProperty = C0C07.LLJJJIL;
                    boolean zBooleanValue = pluginProperty.LIZ().booleanValue();
                    String str3 = ProfileManager.VERSION;
                    if (!zBooleanValue) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    jsonObject.addProperty("video_talk_admin_operate", str);
                    if (!pluginProperty.LIZ().booleanValue()) {
                        str2 = "0";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    jsonObject.addProperty("audio_chat_admin_operate", str2);
                    if (!pluginProperty.LIZ().booleanValue()) {
                        str3 = "0";
                    }
                    jsonObject.addProperty("intimate_chat_admin_operate", str3);
                    if (new SSettingKey<Boolean>() { // from class: X.0C7P
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue().booleanValue()) {
                        if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
                            iIntValue = num.intValue();
                        }
                        if (C270180Abd.LIZ(iIntValue, 32) || C270180Abd.LIZ(iIntValue, 8) || C270180Abd.LIZ(iIntValue, 2)) {
                            jsonObject.addProperty("is_support_pk", (Number) 0);
                        }
                    }
                    return jsonObject;
                }
            }));
        }
        LIZIZ = mapMapOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043 A[Catch: all -> 0x006d, TryCatch #2 {all -> 0x006d, blocks: (B:3:0x0017, B:8:0x0031, B:11:0x0038, B:13:0x003c, B:26:0x0069, B:16:0x0043, B:21:0x005d, B:25:0x0067, B:20:0x0053, B:7:0x0027, B:18:0x0049, B:5:0x001d), top: B:52:0x0017, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.annie.param.GsonMap LIZ(android.net.Uri r14, android.net.Uri r15, com.bytedance.ies.sdk.widgets.DataCenter r16) {
        /*
            java.lang.String r7 = "initialProps"
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r2 = "pa"
            java.lang.String r1 = "c.b.a.l.liv1.pla4.dyn.ann1.ini5"
            java.lang.String r0 = "scheme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            r3 = 1
            r12 = 0
            r9 = 0
            java.lang.String r0 = r14.getQueryParameter(r7)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L43
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L26
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L26
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L26
            goto L31
        L26:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r2, r5, r6)     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r0)     // Catch: java.lang.Throwable -> L6d
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L6d
        L31:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L38
            r4 = r9
        L38:
            org.json.JSONArray r4 = (org.json.JSONArray) r4     // Catch: java.lang.Throwable -> L6d
            if (r4 == 0) goto L43
            int r0 = r4.length()     // Catch: java.lang.Throwable -> L6d
            if (r0 <= 0) goto L43
            goto L69
        L43:
            java.lang.String r0 = r15.getQueryParameter(r7)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L65
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L52
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L52
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L52
            goto L5d
        L52:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r2, r5, r6)     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r0)     // Catch: java.lang.Throwable -> L6d
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L6d
        L5d:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L67
            r4 = r9
            goto L67
        L65:
            r4 = r9
            goto L69
        L67:
            org.json.JSONArray r4 = (org.json.JSONArray) r4     // Catch: java.lang.Throwable -> L6d
        L69:
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L6d
            goto L78
        L6d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r2, r5, r6)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r4)
        L78:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto L7f
            r4 = r9
        L7f:
            org.json.JSONArray r4 = (org.json.JSONArray) r4
            if (r4 != 0) goto L84
            return r9
        L84:
            r0 = 145(0x91, float:2.03E-43)
            kotlin.jvm.internal.AFLambdaS302S0000000_6 r0 = kotlin.jvm.internal.AFLambdaS302S0000000_6.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS302S0000000_6 r0 = (kotlin.jvm.internal.AFLambdaS302S0000000_6) r0
            kotlin.Lazy r8 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            int r5 = r4.length()
            r2 = 0
        L95:
            if (r2 >= r5) goto Ldd
            java.lang.String r10 = r4.optString(r2)
            java.lang.String r0 = "optString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            java.lang.String r0 = ":"
            java.lang.String[] r11 = new java.lang.String[]{r0}
            r14 = 6
            r15 = 0
            r13 = r12
            java.util.List r7 = kotlin.text.StringsKt.split$default(r10, r11, r12, r13, r14, r15)
            java.lang.Object r6 = r7.get(r12)
            java.lang.String r6 = (java.lang.String) r6
            java.util.Map<java.lang.String, X.01l1> r0 = X.C0C7R.LIZIZ
            java.lang.Object r1 = r0.get(r6)
            X.01l1 r1 = (X.InterfaceC466801l1) r1
            if (r1 == 0) goto Lda
            int r0 = r7.size()
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r3, r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.slice(r7, r0)
            r7 = r16
            com.google.gson.JsonObject r1 = r1.LIZ(r7, r0)
            if (r1 == 0) goto Lda
            java.lang.Object r0 = r8.getValue()
            com.google.gson.JsonObject r0 = (com.google.gson.JsonObject) r0
            r0.add(r6, r1)
        Lda:
            int r2 = r2 + 1
            goto L95
        Ldd:
            boolean r0 = r8.isInitialized()
            if (r0 != 0) goto Le4
            return r9
        Le4:
            java.lang.Object r0 = r8.getValue()
            com.google.gson.JsonObject r0 = (com.google.gson.JsonObject) r0
            com.bytedance.android.annie.param.GsonMap r0 = com.bytedance.android.annie.param.UtilsKt.LJIIIIZZ(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C7R.LIZ(android.net.Uri, android.net.Uri, com.bytedance.ies.sdk.widgets.DataCenter):com.bytedance.android.annie.param.GsonMap");
    }
}
