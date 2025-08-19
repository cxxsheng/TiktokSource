package X;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.share.ShareDependService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12TI, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12TI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Activity activity, Bundle shareContent, boolean z) {
        Configuration configuration;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        int i = 1;
        if (activity.isFinishing()) {
            LogUtil.LIZIZ("ShareImageToIMHelper", "shareImageImpl failed, activity is finishing");
            return;
        }
        if (z) {
            shareContent.putBoolean("key_no_read_external_storage", true);
        }
        Resources resources = activity.getResources();
        if (resources == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 2) {
            i = 0;
        }
        shareContent.putInt("is_landScape", i);
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareImageImpl:shareContent= ");
        sb.append(shareContent);
        LogUtil.LIZ("ShareImageToIMHelper", StringBuilderCache.release(sb));
        ShareDependService.LIZ.getClass();
        C1081320e8V.LIZ().LJIJI(activity, shareContent, new OnMicroShareEventListener() { // from class: X.12Ue
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final /* synthetic */ void onDialogClick(String str, String str2) {
                OnMicroShareEventListener.CC.$default$onDialogClick(this, str, str2);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final /* synthetic */ void onDialogHide(String str) {
                OnMicroShareEventListener.CC.$default$onDialogHide(this, str);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final /* synthetic */ void onDialogShow(String str) {
                OnMicroShareEventListener.CC.$default$onDialogShow(this, str);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final /* synthetic */ void onFail(String str, List list) {
                onFail(str);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final void onSuccess(String str) {
                Lazy lazy2 = LogUtil.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("shareGameScreenshot onSuccess resultJsonStr=");
                sb2.append(str);
                LogUtil.LIZ("ShareImageToIMHelper", StringBuilderCache.release(sb2));
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final void onCancel(String str) {
                Lazy lazy2 = LogUtil.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("shareGameScreenshot onCancel resultJsonStr=");
                sb2.append(str);
                LogUtil.LIZ("ShareImageToIMHelper", StringBuilderCache.release(sb2));
                WorldTechMonitor.containerFlow(0L, "screenshot", "share_cancel", "");
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final void onFail(String str) {
                Lazy lazy2 = LogUtil.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("shareGameScreenshot onFail resultJsonStr=");
                sb2.append(str);
                LogUtil.LIZ("ShareImageToIMHelper", StringBuilderCache.release(sb2));
                WorldTechMonitor.containerFlow(0L, "screenshot", "share_fail", "");
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final void onItemClick(String str, boolean z2) {
                Lazy lazy2 = LogUtil.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("shareGameScreenshot onItemClick shareType=");
                sb2.append(str);
                sb2.append(", canCallback=");
                sb2.append(z2);
                LogUtil.LIZ("ShareImageToIMHelper", StringBuilderCache.release(sb2));
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final void onSuccess(String str, List<Object> list) {
                Integer numValueOf;
                onSuccess(str);
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof IMContact) {
                            arrayList.add(obj);
                        }
                    }
                    Activity activity2 = activity;
                    ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJJLJ(activity2, arrayList, new FloatingTipsParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity2.getWindow()), null, null, null, null, null, 62), null, null);
                }
                Lazy lazy2 = LogUtil.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("shareGameScreenshot onSuccess resultJsonStr=");
                sb2.append(str);
                sb2.append(",contractList size:");
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                LogUtil.LIZ("ShareImageToIMHelper", StringBuilderCache.release(sb2));
                WorldTechMonitor.containerFlow(0L, "screenshot", "share_success", "");
            }
        }, false);
    }

    public static void LIZIZ(final Activity activity, final String snapshotPath, final String anchorSceneName, final boolean z, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(snapshotPath, "snapshotPath");
        Intrinsics.checkNotNullParameter(anchorSceneName, "anchorSceneName");
        if (bundle == null) {
            C12QL.LIZ("getImageShareAnchorInfo", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("anchor_scene_name", anchorSceneName)), new VBridgeCallback() { // from class: X.12TH
                @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                public final void onTimeout() {
                    LogUtil.LIZ("ShareImageToIMHelper", "[share]getImageShareAnchorInfo onTimeout");
                    WorldTechMonitor.monitorException("screenshot", "[share]getImageShareAnchorInfo onTimeout");
                }

                @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                public final void onSuccess(JSONObject jSONObject) throws JSONException {
                    Lazy lazy = LogUtil.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[share]getImageShareAnchorInfo onSuccess data=");
                    sb.append(jSONObject);
                    LogUtil.LIZ("ShareImageToIMHelper", StringBuilderCache.release(sb));
                    if (jSONObject != null) {
                        Bundle bundleLJFF = C19800512Si.LJFF(jSONObject);
                        bundleLJFF.putString("anchor_scene_name", anchorSceneName);
                        bundleLJFF.putString("mp_share_image_path", snapshotPath);
                        C12TI.LIZ(activity, bundleLJFF, z);
                        String anchorSceneName2 = anchorSceneName;
                        Intrinsics.checkNotNullParameter(anchorSceneName2, "anchorSceneName");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("share_scene", anchorSceneName2);
                        C12QO.LIZ("hamlet_world_im_share_image_api_call", jSONObject2);
                        return;
                    }
                    WorldTechMonitor.monitorException("screenshot", "[share]getImageShareAnchorInfo data is null");
                    if (C12TL.LIZJ()) {
                        C12TL.LJ(activity, "【仅内测显示】获取锚点信息空，图片分享不带锚点", new DuxToastCenterLocation(0, 0));
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("mp_share_image_path", snapshotPath);
                    C12TI.LIZ(activity, bundle2, z);
                }

                @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                public final void onFailed(int i, String str) {
                    Lazy lazy = LogUtil.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[share]getImageShareAnchorInfo onFailed code=");
                    sb.append(i);
                    sb.append(", failMsg=");
                    sb.append(str);
                    LogUtil.LIZ("ShareImageToIMHelper", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[share]getImageShareAnchorInfo onFailed code=");
                    sb2.append(i);
                    sb2.append(", failMsg=");
                    sb2.append(str);
                    WorldTechMonitor.monitorException("screenshot", StringBuilderCache.release(sb2));
                    if (C12TL.LIZJ()) {
                        C12TL.LJ(activity, "【仅内测显示】获取锚点信息失败，图片分享不带锚点", new DuxToastCenterLocation(0, 0));
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("mp_share_image_path", snapshotPath);
                    C12TI.LIZ(activity, bundle2, z);
                }
            });
            return;
        }
        bundle.putString("mp_share_image_path", snapshotPath);
        LIZ(activity, bundle, z);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("share_scene", anchorSceneName);
        C12QO.LIZ("hamlet_world_im_share_image_api_call", jSONObject);
    }
}
