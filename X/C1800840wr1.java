package X;

import Y.ACListenerS16S0200000_2;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.constant.PrivacyScopeAuthorizeStatus;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeUIManager;
import com.bytedance.minigame.merge.appbase.auth.ui.view.MaxWHLinearLayout;
import com.bytedance.minigame.merge.appbase.auth.util.AuthDialogUtil;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.facialverify.FacialVerifyProtocolActivity;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0wr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1800840wr1 extends MiniGameAuthorizeUIManager {
    public final HashMap<String, Integer> LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1800840wr1(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        HashMap<String, Integer> map = new HashMap<>();
        this.LIZ = map;
        Integer numValueOf = Integer.valueOf(R.string.__res_0x7f1158f3);
        map.put("android.permission.ACCESS_COARSE_LOCATION", numValueOf);
        map.put("android.permission.ACCESS_FINE_LOCATION", numValueOf);
        map.put("android.permission.READ_CONTACTS", Integer.valueOf(R.string.__res_0x7f1158f0));
        map.put("android.permission.CAMERA", Integer.valueOf(R.string.__res_0x7f1158ef));
        map.put("android.permission.RECORD_AUDIO", Integer.valueOf(R.string.__res_0x7f1158f5));
        map.put("android.permission.READ_PHONE_STATE", Integer.valueOf(R.string.__res_0x7f1158f4));
        Integer numValueOf2 = Integer.valueOf(R.string.__res_0x7f1158f1);
        map.put("android.permission.WRITE_EXTERNAL_STORAGE", numValueOf2);
        map.put("android.permission.READ_EXTERNAL_STORAGE", numValueOf2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    @Override // com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeUIManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getPermissionDesc(com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r3) {
        /*
            r2 = this;
            java.lang.String r0 = "bdpPermission"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r2.getAppContext()
            java.lang.Class<com.minigame.merge.miniapp.pkg.PkgSources> r0 = com.minigame.merge.miniapp.pkg.PkgSources.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.minigame.merge.miniapp.pkg.PkgSources r0 = (com.minigame.merge.miniapp.pkg.PkgSources) r0
            com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r0 = r0.getAppConfigCache()
            if (r0 == 0) goto L72
            com.bytedance.bdp.app.miniapp.pkg.config.AuthorizeDescription r1 = r0.getAuthorizeDescription()
            if (r1 == 0) goto L72
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions.LOCATION
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L6d
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions.CACHE_LOCATION
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L6d
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions.RECORD_AUDIO
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L46
            java.lang.String r1 = r1.getRecord()
        L39:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L75
            java.lang.String r0 = "{\n            subtitle\n        }"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L46:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions.CAMERA
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L53
            java.lang.String r1 = r1.getCamera()
            goto L39
        L53:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions.ALBUM
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L60
            java.lang.String r1 = r1.getAlbum()
            goto L39
        L60:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions.ADDRESS
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L72
            java.lang.String r1 = r1.getAddress()
            goto L39
        L6d:
            java.lang.String r1 = r1.getUserLocation()
            goto L39
        L72:
            java.lang.String r1 = ""
            goto L39
        L75:
            java.lang.String r1 = super.getPermissionDesc(r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1800840wr1.getPermissionDesc(com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009c  */
    @Override // com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeUIManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getPermissionName(com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r3) {
        /*
            r2 = this;
            java.lang.String r0 = "bdpPermission"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService> r0 = com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService r0 = (com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService) r0
            X.0wr4 r1 = r0.getPermissionCustomDialogMsgEntity()
            if (r1 == 0) goto L9c
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.USER_INFO
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L2e
            java.lang.String r1 = r1.LIZ
        L21:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L9f
            java.lang.String r0 = "{\n            msg\n        }"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L2e:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.LOCATION
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L39
            java.lang.String r1 = r1.LIZIZ
            goto L21
        L39:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.RECORD_AUDIO
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L44
            java.lang.String r1 = r1.LIZJ
            goto L21
        L44:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.CAMERA
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L4f
            java.lang.String r1 = r1.LIZLLL
            goto L21
        L4f:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.ALBUM
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L5a
            java.lang.String r1 = r1.LJ
            goto L21
        L5a:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.ADDRESS
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L65
            java.lang.String r1 = r1.LJFF
            goto L21
        L65:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.PHONE_NUMBER
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L70
            java.lang.String r1 = r1.LJI
            goto L21
        L70:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.FACIAL_VERIFY
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L7b
            java.lang.String r1 = r1.LJII
            goto L21
        L7b:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.SUBSCRIBE_MESSAGE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L86
            java.lang.String r1 = r1.LJIIIIZZ
            goto L21
        L86:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.GENERAL_INFO
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L91
            java.lang.String r1 = r1.LJIIIZ
            goto L21
        L91:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.SCREEN_RECORD
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L9c
            java.lang.String r1 = r1.LJIIJ
            goto L21
        L9c:
            java.lang.String r1 = ""
            goto L21
        L9f:
            java.lang.String r1 = super.getPermissionName(r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1800840wr1.getPermissionName(com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission):java.lang.String");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009f A[Catch: Exception -> 0x0111, TryCatch #1 {Exception -> 0x0111, blocks: (B:20:0x007c, B:21:0x0080, B:23:0x0085, B:32:0x009f, B:26:0x008d, B:42:0x00dd, B:29:0x0097, B:33:0x00ac, B:35:0x00b4, B:36:0x00c0, B:38:0x00c8, B:39:0x00d4, B:43:0x00e9, B:45:0x00f1, B:46:0x00fd, B:48:0x0105), top: B:66:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd A[Catch: Exception -> 0x0111, TryCatch #1 {Exception -> 0x0111, blocks: (B:20:0x007c, B:21:0x0080, B:23:0x0085, B:32:0x009f, B:26:0x008d, B:42:0x00dd, B:29:0x0097, B:33:0x00ac, B:35:0x00b4, B:36:0x00c0, B:38:0x00c8, B:39:0x00d4, B:43:0x00e9, B:45:0x00f1, B:46:0x00fd, B:48:0x0105), top: B:66:0x007c }] */
    @Override // com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeUIManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleSystemNeverShowPermissionDialog(final android.app.Activity r13, java.lang.String[] r14) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1800840wr1.handleSystemNeverShowPermissionDialog(android.app.Activity, java.lang.String[]):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [T, android.app.Dialog] */
    @Override // com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeUIManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public void onAuthViewEvent(IAuthDialog authDialog, AuthEvent eventType, JSONObject jSONObject) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(authDialog, "authDialog");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int i = C1800890wr6.LIZ[eventType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (jSONObject != null) {
                            numValueOf = Integer.valueOf(jSONObject.optInt("permission_id", -1));
                        } else {
                            numValueOf = null;
                        }
                        int permissionId = MiniGamePermissions.FACIAL_VERIFY.getPermissionId();
                        if (numValueOf != null && numValueOf.intValue() == permissionId) {
                            BdpAppContext appContext = getAppContext();
                            String strOptString = jSONObject.optString("pay_type", "");
                            int i2 = C482310Ip0.LIZIZ;
                            C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_face_auth_popup_show", appContext, appContext.getAppInfo().getSchemeInfo(), null);
                            c473260IaPLIZ.LIZ.kv("start_type", "payment");
                            c473260IaPLIZ.LIZ.kv("pay_type", strOptString);
                            c473260IaPLIZ.LIZ();
                            return;
                        }
                        return;
                    }
                    return;
                }
                Activity currentActivity = getCurrentActivity();
                if (currentActivity == null) {
                    return;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                View view = LayoutInflater.from(currentActivity).inflate(R.layout.__res_0x7f0d2581, (ViewGroup) null);
                MaxWHLinearLayout maxWHLinearLayout = (MaxWHLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nqf);
                AuthDialogUtil.DialogStyle adjustMultiPermissionDialogStyle = AuthDialogUtil.getAdjustMultiPermissionDialogStyle(currentActivity);
                maxWHLinearLayout.setMaxWidthAndHeight(adjustMultiPermissionDialogStyle.getMaxWidth(), adjustMultiPermissionDialogStyle.getMaxHeight());
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nqg);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nqe);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nqd);
                View contentView = authDialog.getContentView();
                Intrinsics.checkNotNullExpressionValue(contentView, "authDialog.contentView");
                final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(contentView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(250L);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(contentView, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat2.setDuration(250L);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(objectAnimatorOfFloat, objectRef, 257));
                textView.setText(currentActivity.getResources().getString(R.string.__res_0x7f115b8e));
                textView2.setText(C491010J7g.LIZ(getAppContext()));
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
                textView2.setHighlightColor(ResUtils.getColor(currentActivity, R.color.__res_0x7f061367));
                BdpAppContext appContext2 = getAppContext();
                Intrinsics.checkNotNullExpressionValue(view, "view");
                ?? GeneratePermissionDialog = AuthDialogUtil.generatePermissionDialog(appContext2, currentActivity, view, true);
                objectRef.element = GeneratePermissionDialog;
                GeneratePermissionDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0mq3
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        objectAnimatorOfFloat.start();
                    }
                });
                if (currentActivity.isFinishing()) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show((Dialog) objectRef.element);
                objectAnimatorOfFloat2.start();
                return;
            }
            Activity currentActivity2 = getCurrentActivity();
            if (currentActivity2 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity2, new Intent(currentActivity2, (Class<?>) FacialVerifyProtocolActivity.class));
            return;
        }
        String privacyPolicyUrl = getAppContext().getAppInfo().getPrivacyPolicyUrl();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Uri.encode(privacyPolicyUrl));
        sb.append("&title=");
        sb.append(Uri.encode(getAppContext().getApplicationContext().getString(R.string.__res_0x7f115a65)));
        sb.append("&hide_bar=0");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
        sb2.append("://webview?url=");
        sb2.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb2);
        Activity currentActivity3 = getCurrentActivity();
        if (currentActivity3 == null || !(currentActivity3 instanceof ActivityC489520J1n)) {
            return;
        }
        C491450J8y.LJIIIZ(getAppContext(), currentActivity3, strRelease2, null);
    }

    @Override // com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeUIManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public final AuthViewProperty createAuthViewProperty(int i, List<? extends PermissionInfoEntity> permissionInfoList, Integer num, PrivacyScopeAuthorizeStatus privacyScopeAuthorizeStatus) {
        String string;
        Intrinsics.checkNotNullParameter(permissionInfoList, "permissionInfoList");
        Intrinsics.checkNotNullParameter(privacyScopeAuthorizeStatus, "privacyScopeAuthorizeStatus");
        AuthViewProperty authViewPropertyCreateAuthViewProperty = super.createAuthViewProperty(i, permissionInfoList, num, privacyScopeAuthorizeStatus);
        if (i == 1 && authViewPropertyCreateAuthViewProperty != null) {
            List<PermissionInfoEntity> list = authViewPropertyCreateAuthViewProperty.permissionInfo;
            Intrinsics.checkNotNullExpressionValue(list, "createAuthViewProperty.permissionInfo");
            if (list.size() > 0) {
                PermissionInfoEntity permissionInfoEntity = list.get(0);
                String str = permissionInfoEntity.permissionSuffix;
                if (!TextUtils.isEmpty(str)) {
                    if (TextUtils.isEmpty(str)) {
                        string = null;
                    } else {
                        StringBuilder sb = new StringBuilder();
                        int i2 = 46;
                        for (char c : str.toCharArray()) {
                            if (i2 >= 2) {
                                sb.append(c);
                            } else {
                                if (i2 != 1) {
                                    break;
                                }
                                if (!C0HV1.LIZ(c)) {
                                    sb.append(c);
                                }
                            }
                            i2 = C0HV1.LIZ(c) ? i2 - 2 : i2 - 1;
                        }
                        string = sb.toString();
                        if (!string.contentEquals(str)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(string);
                            sb2.append("...");
                            string = StringBuilderCache.release(sb2);
                        }
                    }
                    Intrinsics.checkNotNullExpressionValue(string, "trimString(permissionSuffix, 46, false, \"...\")");
                    permissionInfoEntity.permissionSuffix = string;
                }
            }
        }
        return authViewPropertyCreateAuthViewProperty;
    }
}
