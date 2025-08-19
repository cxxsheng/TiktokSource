package X;

import Y.ACallableS14S1000000_34;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.FormatAdaptConfig;
import com.ss.android.ugc.aweme.im.abtest.FormatIMConfigSetting;
import com.ss.android.ugc.aweme.im.abtest.ImThreadSetting;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.enter.ChatRoomEnterAction;
import com.ss.android.ugc.aweme.im.enter.CheckGroupDissolvedInterceptorV2;
import com.ss.android.ugc.aweme.im.enter.CheckGroupKickoffInterceptorV2;
import com.ss.android.ugc.aweme.im.enter.EnterChatEngine$start$1;
import com.ss.android.ugc.aweme.im.enter.OpenChatInterceptorV2;
import com.ss.android.ugc.aweme.im.enter.SingleChatUserInfoInterceptorV2;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMLivePip;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMPreloadWithRedDot;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ThreadInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;

/* renamed from: X.0ux1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727680ux1 {
    /* JADX WARN: Removed duplicated region for block: B:103:0x016a A[Catch: Exception -> 0x0253, TryCatch #0 {Exception -> 0x0253, blocks: (B:6:0x000f, B:9:0x001a, B:13:0x0022, B:15:0x0028, B:17:0x002e, B:19:0x0034, B:21:0x003e, B:27:0x005b, B:29:0x0069, B:31:0x0071, B:33:0x0077, B:35:0x007d, B:37:0x0087, B:38:0x008a, B:40:0x0092, B:42:0x0098, B:44:0x009e, B:46:0x00a8, B:47:0x00ab, B:49:0x00b9, B:51:0x00c1, B:53:0x00c7, B:55:0x00cd, B:57:0x00d7, B:58:0x00da, B:60:0x00e2, B:61:0x00e6, B:63:0x00ec, B:64:0x00ef, B:66:0x00f8, B:68:0x00fe, B:70:0x0104, B:73:0x010d, B:74:0x0110, B:76:0x0118, B:78:0x011e, B:80:0x0124, B:82:0x012d, B:83:0x0130, B:87:0x013c, B:89:0x0142, B:92:0x0149, B:93:0x014c, B:95:0x0152, B:97:0x0158, B:100:0x015f, B:101:0x0162, B:103:0x016a, B:104:0x016e, B:106:0x0176, B:112:0x0196, B:113:0x0199, B:115:0x01a1, B:116:0x01a5, B:118:0x01ab, B:119:0x01ae, B:121:0x01b6, B:122:0x01ba, B:124:0x01c0, B:125:0x01c3, B:127:0x01cb, B:128:0x01cf, B:130:0x01d5, B:131:0x01d8, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:137:0x01ed, B:139:0x01f5, B:144:0x0202, B:146:0x0208, B:147:0x020f, B:149:0x0217, B:151:0x021d, B:153:0x0223, B:155:0x0229, B:156:0x022c, B:158:0x0230, B:160:0x0238, B:162:0x023e, B:163:0x0241, B:165:0x0249, B:167:0x024f, B:22:0x0045, B:24:0x004b, B:26:0x0055), top: B:173:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0176 A[Catch: Exception -> 0x0253, TryCatch #0 {Exception -> 0x0253, blocks: (B:6:0x000f, B:9:0x001a, B:13:0x0022, B:15:0x0028, B:17:0x002e, B:19:0x0034, B:21:0x003e, B:27:0x005b, B:29:0x0069, B:31:0x0071, B:33:0x0077, B:35:0x007d, B:37:0x0087, B:38:0x008a, B:40:0x0092, B:42:0x0098, B:44:0x009e, B:46:0x00a8, B:47:0x00ab, B:49:0x00b9, B:51:0x00c1, B:53:0x00c7, B:55:0x00cd, B:57:0x00d7, B:58:0x00da, B:60:0x00e2, B:61:0x00e6, B:63:0x00ec, B:64:0x00ef, B:66:0x00f8, B:68:0x00fe, B:70:0x0104, B:73:0x010d, B:74:0x0110, B:76:0x0118, B:78:0x011e, B:80:0x0124, B:82:0x012d, B:83:0x0130, B:87:0x013c, B:89:0x0142, B:92:0x0149, B:93:0x014c, B:95:0x0152, B:97:0x0158, B:100:0x015f, B:101:0x0162, B:103:0x016a, B:104:0x016e, B:106:0x0176, B:112:0x0196, B:113:0x0199, B:115:0x01a1, B:116:0x01a5, B:118:0x01ab, B:119:0x01ae, B:121:0x01b6, B:122:0x01ba, B:124:0x01c0, B:125:0x01c3, B:127:0x01cb, B:128:0x01cf, B:130:0x01d5, B:131:0x01d8, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:137:0x01ed, B:139:0x01f5, B:144:0x0202, B:146:0x0208, B:147:0x020f, B:149:0x0217, B:151:0x021d, B:153:0x0223, B:155:0x0229, B:156:0x022c, B:158:0x0230, B:160:0x0238, B:162:0x023e, B:163:0x0241, B:165:0x0249, B:167:0x024f, B:22:0x0045, B:24:0x004b, B:26:0x0055), top: B:173:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a1 A[Catch: Exception -> 0x0253, TryCatch #0 {Exception -> 0x0253, blocks: (B:6:0x000f, B:9:0x001a, B:13:0x0022, B:15:0x0028, B:17:0x002e, B:19:0x0034, B:21:0x003e, B:27:0x005b, B:29:0x0069, B:31:0x0071, B:33:0x0077, B:35:0x007d, B:37:0x0087, B:38:0x008a, B:40:0x0092, B:42:0x0098, B:44:0x009e, B:46:0x00a8, B:47:0x00ab, B:49:0x00b9, B:51:0x00c1, B:53:0x00c7, B:55:0x00cd, B:57:0x00d7, B:58:0x00da, B:60:0x00e2, B:61:0x00e6, B:63:0x00ec, B:64:0x00ef, B:66:0x00f8, B:68:0x00fe, B:70:0x0104, B:73:0x010d, B:74:0x0110, B:76:0x0118, B:78:0x011e, B:80:0x0124, B:82:0x012d, B:83:0x0130, B:87:0x013c, B:89:0x0142, B:92:0x0149, B:93:0x014c, B:95:0x0152, B:97:0x0158, B:100:0x015f, B:101:0x0162, B:103:0x016a, B:104:0x016e, B:106:0x0176, B:112:0x0196, B:113:0x0199, B:115:0x01a1, B:116:0x01a5, B:118:0x01ab, B:119:0x01ae, B:121:0x01b6, B:122:0x01ba, B:124:0x01c0, B:125:0x01c3, B:127:0x01cb, B:128:0x01cf, B:130:0x01d5, B:131:0x01d8, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:137:0x01ed, B:139:0x01f5, B:144:0x0202, B:146:0x0208, B:147:0x020f, B:149:0x0217, B:151:0x021d, B:153:0x0223, B:155:0x0229, B:156:0x022c, B:158:0x0230, B:160:0x0238, B:162:0x023e, B:163:0x0241, B:165:0x0249, B:167:0x024f, B:22:0x0045, B:24:0x004b, B:26:0x0055), top: B:173:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ab A[Catch: Exception -> 0x0253, TryCatch #0 {Exception -> 0x0253, blocks: (B:6:0x000f, B:9:0x001a, B:13:0x0022, B:15:0x0028, B:17:0x002e, B:19:0x0034, B:21:0x003e, B:27:0x005b, B:29:0x0069, B:31:0x0071, B:33:0x0077, B:35:0x007d, B:37:0x0087, B:38:0x008a, B:40:0x0092, B:42:0x0098, B:44:0x009e, B:46:0x00a8, B:47:0x00ab, B:49:0x00b9, B:51:0x00c1, B:53:0x00c7, B:55:0x00cd, B:57:0x00d7, B:58:0x00da, B:60:0x00e2, B:61:0x00e6, B:63:0x00ec, B:64:0x00ef, B:66:0x00f8, B:68:0x00fe, B:70:0x0104, B:73:0x010d, B:74:0x0110, B:76:0x0118, B:78:0x011e, B:80:0x0124, B:82:0x012d, B:83:0x0130, B:87:0x013c, B:89:0x0142, B:92:0x0149, B:93:0x014c, B:95:0x0152, B:97:0x0158, B:100:0x015f, B:101:0x0162, B:103:0x016a, B:104:0x016e, B:106:0x0176, B:112:0x0196, B:113:0x0199, B:115:0x01a1, B:116:0x01a5, B:118:0x01ab, B:119:0x01ae, B:121:0x01b6, B:122:0x01ba, B:124:0x01c0, B:125:0x01c3, B:127:0x01cb, B:128:0x01cf, B:130:0x01d5, B:131:0x01d8, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:137:0x01ed, B:139:0x01f5, B:144:0x0202, B:146:0x0208, B:147:0x020f, B:149:0x0217, B:151:0x021d, B:153:0x0223, B:155:0x0229, B:156:0x022c, B:158:0x0230, B:160:0x0238, B:162:0x023e, B:163:0x0241, B:165:0x0249, B:167:0x024f, B:22:0x0045, B:24:0x004b, B:26:0x0055), top: B:173:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b6 A[Catch: Exception -> 0x0253, TryCatch #0 {Exception -> 0x0253, blocks: (B:6:0x000f, B:9:0x001a, B:13:0x0022, B:15:0x0028, B:17:0x002e, B:19:0x0034, B:21:0x003e, B:27:0x005b, B:29:0x0069, B:31:0x0071, B:33:0x0077, B:35:0x007d, B:37:0x0087, B:38:0x008a, B:40:0x0092, B:42:0x0098, B:44:0x009e, B:46:0x00a8, B:47:0x00ab, B:49:0x00b9, B:51:0x00c1, B:53:0x00c7, B:55:0x00cd, B:57:0x00d7, B:58:0x00da, B:60:0x00e2, B:61:0x00e6, B:63:0x00ec, B:64:0x00ef, B:66:0x00f8, B:68:0x00fe, B:70:0x0104, B:73:0x010d, B:74:0x0110, B:76:0x0118, B:78:0x011e, B:80:0x0124, B:82:0x012d, B:83:0x0130, B:87:0x013c, B:89:0x0142, B:92:0x0149, B:93:0x014c, B:95:0x0152, B:97:0x0158, B:100:0x015f, B:101:0x0162, B:103:0x016a, B:104:0x016e, B:106:0x0176, B:112:0x0196, B:113:0x0199, B:115:0x01a1, B:116:0x01a5, B:118:0x01ab, B:119:0x01ae, B:121:0x01b6, B:122:0x01ba, B:124:0x01c0, B:125:0x01c3, B:127:0x01cb, B:128:0x01cf, B:130:0x01d5, B:131:0x01d8, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:137:0x01ed, B:139:0x01f5, B:144:0x0202, B:146:0x0208, B:147:0x020f, B:149:0x0217, B:151:0x021d, B:153:0x0223, B:155:0x0229, B:156:0x022c, B:158:0x0230, B:160:0x0238, B:162:0x023e, B:163:0x0241, B:165:0x0249, B:167:0x024f, B:22:0x0045, B:24:0x004b, B:26:0x0055), top: B:173:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c0 A[Catch: Exception -> 0x0253, TryCatch #0 {Exception -> 0x0253, blocks: (B:6:0x000f, B:9:0x001a, B:13:0x0022, B:15:0x0028, B:17:0x002e, B:19:0x0034, B:21:0x003e, B:27:0x005b, B:29:0x0069, B:31:0x0071, B:33:0x0077, B:35:0x007d, B:37:0x0087, B:38:0x008a, B:40:0x0092, B:42:0x0098, B:44:0x009e, B:46:0x00a8, B:47:0x00ab, B:49:0x00b9, B:51:0x00c1, B:53:0x00c7, B:55:0x00cd, B:57:0x00d7, B:58:0x00da, B:60:0x00e2, B:61:0x00e6, B:63:0x00ec, B:64:0x00ef, B:66:0x00f8, B:68:0x00fe, B:70:0x0104, B:73:0x010d, B:74:0x0110, B:76:0x0118, B:78:0x011e, B:80:0x0124, B:82:0x012d, B:83:0x0130, B:87:0x013c, B:89:0x0142, B:92:0x0149, B:93:0x014c, B:95:0x0152, B:97:0x0158, B:100:0x015f, B:101:0x0162, B:103:0x016a, B:104:0x016e, B:106:0x0176, B:112:0x0196, B:113:0x0199, B:115:0x01a1, B:116:0x01a5, B:118:0x01ab, B:119:0x01ae, B:121:0x01b6, B:122:0x01ba, B:124:0x01c0, B:125:0x01c3, B:127:0x01cb, B:128:0x01cf, B:130:0x01d5, B:131:0x01d8, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:137:0x01ed, B:139:0x01f5, B:144:0x0202, B:146:0x0208, B:147:0x020f, B:149:0x0217, B:151:0x021d, B:153:0x0223, B:155:0x0229, B:156:0x022c, B:158:0x0230, B:160:0x0238, B:162:0x023e, B:163:0x0241, B:165:0x0249, B:167:0x024f, B:22:0x0045, B:24:0x004b, B:26:0x0055), top: B:173:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01cb A[Catch: Exception -> 0x0253, TryCatch #0 {Exception -> 0x0253, blocks: (B:6:0x000f, B:9:0x001a, B:13:0x0022, B:15:0x0028, B:17:0x002e, B:19:0x0034, B:21:0x003e, B:27:0x005b, B:29:0x0069, B:31:0x0071, B:33:0x0077, B:35:0x007d, B:37:0x0087, B:38:0x008a, B:40:0x0092, B:42:0x0098, B:44:0x009e, B:46:0x00a8, B:47:0x00ab, B:49:0x00b9, B:51:0x00c1, B:53:0x00c7, B:55:0x00cd, B:57:0x00d7, B:58:0x00da, B:60:0x00e2, B:61:0x00e6, B:63:0x00ec, B:64:0x00ef, B:66:0x00f8, B:68:0x00fe, B:70:0x0104, B:73:0x010d, B:74:0x0110, B:76:0x0118, B:78:0x011e, B:80:0x0124, B:82:0x012d, B:83:0x0130, B:87:0x013c, B:89:0x0142, B:92:0x0149, B:93:0x014c, B:95:0x0152, B:97:0x0158, B:100:0x015f, B:101:0x0162, B:103:0x016a, B:104:0x016e, B:106:0x0176, B:112:0x0196, B:113:0x0199, B:115:0x01a1, B:116:0x01a5, B:118:0x01ab, B:119:0x01ae, B:121:0x01b6, B:122:0x01ba, B:124:0x01c0, B:125:0x01c3, B:127:0x01cb, B:128:0x01cf, B:130:0x01d5, B:131:0x01d8, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:137:0x01ed, B:139:0x01f5, B:144:0x0202, B:146:0x0208, B:147:0x020f, B:149:0x0217, B:151:0x021d, B:153:0x0223, B:155:0x0229, B:156:0x022c, B:158:0x0230, B:160:0x0238, B:162:0x023e, B:163:0x0241, B:165:0x0249, B:167:0x024f, B:22:0x0045, B:24:0x004b, B:26:0x0055), top: B:173:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01d5 A[Catch: Exception -> 0x0253, TryCatch #0 {Exception -> 0x0253, blocks: (B:6:0x000f, B:9:0x001a, B:13:0x0022, B:15:0x0028, B:17:0x002e, B:19:0x0034, B:21:0x003e, B:27:0x005b, B:29:0x0069, B:31:0x0071, B:33:0x0077, B:35:0x007d, B:37:0x0087, B:38:0x008a, B:40:0x0092, B:42:0x0098, B:44:0x009e, B:46:0x00a8, B:47:0x00ab, B:49:0x00b9, B:51:0x00c1, B:53:0x00c7, B:55:0x00cd, B:57:0x00d7, B:58:0x00da, B:60:0x00e2, B:61:0x00e6, B:63:0x00ec, B:64:0x00ef, B:66:0x00f8, B:68:0x00fe, B:70:0x0104, B:73:0x010d, B:74:0x0110, B:76:0x0118, B:78:0x011e, B:80:0x0124, B:82:0x012d, B:83:0x0130, B:87:0x013c, B:89:0x0142, B:92:0x0149, B:93:0x014c, B:95:0x0152, B:97:0x0158, B:100:0x015f, B:101:0x0162, B:103:0x016a, B:104:0x016e, B:106:0x0176, B:112:0x0196, B:113:0x0199, B:115:0x01a1, B:116:0x01a5, B:118:0x01ab, B:119:0x01ae, B:121:0x01b6, B:122:0x01ba, B:124:0x01c0, B:125:0x01c3, B:127:0x01cb, B:128:0x01cf, B:130:0x01d5, B:131:0x01d8, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:137:0x01ed, B:139:0x01f5, B:144:0x0202, B:146:0x0208, B:147:0x020f, B:149:0x0217, B:151:0x021d, B:153:0x0223, B:155:0x0229, B:156:0x022c, B:158:0x0230, B:160:0x0238, B:162:0x023e, B:163:0x0241, B:165:0x0249, B:167:0x024f, B:22:0x0045, B:24:0x004b, B:26:0x0055), top: B:173:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01e0 A[Catch: Exception -> 0x0253, TryCatch #0 {Exception -> 0x0253, blocks: (B:6:0x000f, B:9:0x001a, B:13:0x0022, B:15:0x0028, B:17:0x002e, B:19:0x0034, B:21:0x003e, B:27:0x005b, B:29:0x0069, B:31:0x0071, B:33:0x0077, B:35:0x007d, B:37:0x0087, B:38:0x008a, B:40:0x0092, B:42:0x0098, B:44:0x009e, B:46:0x00a8, B:47:0x00ab, B:49:0x00b9, B:51:0x00c1, B:53:0x00c7, B:55:0x00cd, B:57:0x00d7, B:58:0x00da, B:60:0x00e2, B:61:0x00e6, B:63:0x00ec, B:64:0x00ef, B:66:0x00f8, B:68:0x00fe, B:70:0x0104, B:73:0x010d, B:74:0x0110, B:76:0x0118, B:78:0x011e, B:80:0x0124, B:82:0x012d, B:83:0x0130, B:87:0x013c, B:89:0x0142, B:92:0x0149, B:93:0x014c, B:95:0x0152, B:97:0x0158, B:100:0x015f, B:101:0x0162, B:103:0x016a, B:104:0x016e, B:106:0x0176, B:112:0x0196, B:113:0x0199, B:115:0x01a1, B:116:0x01a5, B:118:0x01ab, B:119:0x01ae, B:121:0x01b6, B:122:0x01ba, B:124:0x01c0, B:125:0x01c3, B:127:0x01cb, B:128:0x01cf, B:130:0x01d5, B:131:0x01d8, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:137:0x01ed, B:139:0x01f5, B:144:0x0202, B:146:0x0208, B:147:0x020f, B:149:0x0217, B:151:0x021d, B:153:0x0223, B:155:0x0229, B:156:0x022c, B:158:0x0230, B:160:0x0238, B:162:0x023e, B:163:0x0241, B:165:0x0249, B:167:0x024f, B:22:0x0045, B:24:0x004b, B:26:0x0055), top: B:173:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ea A[Catch: Exception -> 0x0253, TryCatch #0 {Exception -> 0x0253, blocks: (B:6:0x000f, B:9:0x001a, B:13:0x0022, B:15:0x0028, B:17:0x002e, B:19:0x0034, B:21:0x003e, B:27:0x005b, B:29:0x0069, B:31:0x0071, B:33:0x0077, B:35:0x007d, B:37:0x0087, B:38:0x008a, B:40:0x0092, B:42:0x0098, B:44:0x009e, B:46:0x00a8, B:47:0x00ab, B:49:0x00b9, B:51:0x00c1, B:53:0x00c7, B:55:0x00cd, B:57:0x00d7, B:58:0x00da, B:60:0x00e2, B:61:0x00e6, B:63:0x00ec, B:64:0x00ef, B:66:0x00f8, B:68:0x00fe, B:70:0x0104, B:73:0x010d, B:74:0x0110, B:76:0x0118, B:78:0x011e, B:80:0x0124, B:82:0x012d, B:83:0x0130, B:87:0x013c, B:89:0x0142, B:92:0x0149, B:93:0x014c, B:95:0x0152, B:97:0x0158, B:100:0x015f, B:101:0x0162, B:103:0x016a, B:104:0x016e, B:106:0x0176, B:112:0x0196, B:113:0x0199, B:115:0x01a1, B:116:0x01a5, B:118:0x01ab, B:119:0x01ae, B:121:0x01b6, B:122:0x01ba, B:124:0x01c0, B:125:0x01c3, B:127:0x01cb, B:128:0x01cf, B:130:0x01d5, B:131:0x01d8, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:137:0x01ed, B:139:0x01f5, B:144:0x0202, B:146:0x0208, B:147:0x020f, B:149:0x0217, B:151:0x021d, B:153:0x0223, B:155:0x0229, B:156:0x022c, B:158:0x0230, B:160:0x0238, B:162:0x023e, B:163:0x0241, B:165:0x0249, B:167:0x024f, B:22:0x0045, B:24:0x004b, B:26:0x0055), top: B:173:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013c A[Catch: Exception -> 0x0253, TRY_ENTER, TryCatch #0 {Exception -> 0x0253, blocks: (B:6:0x000f, B:9:0x001a, B:13:0x0022, B:15:0x0028, B:17:0x002e, B:19:0x0034, B:21:0x003e, B:27:0x005b, B:29:0x0069, B:31:0x0071, B:33:0x0077, B:35:0x007d, B:37:0x0087, B:38:0x008a, B:40:0x0092, B:42:0x0098, B:44:0x009e, B:46:0x00a8, B:47:0x00ab, B:49:0x00b9, B:51:0x00c1, B:53:0x00c7, B:55:0x00cd, B:57:0x00d7, B:58:0x00da, B:60:0x00e2, B:61:0x00e6, B:63:0x00ec, B:64:0x00ef, B:66:0x00f8, B:68:0x00fe, B:70:0x0104, B:73:0x010d, B:74:0x0110, B:76:0x0118, B:78:0x011e, B:80:0x0124, B:82:0x012d, B:83:0x0130, B:87:0x013c, B:89:0x0142, B:92:0x0149, B:93:0x014c, B:95:0x0152, B:97:0x0158, B:100:0x015f, B:101:0x0162, B:103:0x016a, B:104:0x016e, B:106:0x0176, B:112:0x0196, B:113:0x0199, B:115:0x01a1, B:116:0x01a5, B:118:0x01ab, B:119:0x01ae, B:121:0x01b6, B:122:0x01ba, B:124:0x01c0, B:125:0x01c3, B:127:0x01cb, B:128:0x01cf, B:130:0x01d5, B:131:0x01d8, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:137:0x01ed, B:139:0x01f5, B:144:0x0202, B:146:0x0208, B:147:0x020f, B:149:0x0217, B:151:0x021d, B:153:0x0223, B:155:0x0229, B:156:0x022c, B:158:0x0230, B:160:0x0238, B:162:0x023e, B:163:0x0241, B:165:0x0249, B:167:0x024f, B:22:0x0045, B:24:0x004b, B:26:0x0055), top: B:173:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0152 A[Catch: Exception -> 0x0253, TryCatch #0 {Exception -> 0x0253, blocks: (B:6:0x000f, B:9:0x001a, B:13:0x0022, B:15:0x0028, B:17:0x002e, B:19:0x0034, B:21:0x003e, B:27:0x005b, B:29:0x0069, B:31:0x0071, B:33:0x0077, B:35:0x007d, B:37:0x0087, B:38:0x008a, B:40:0x0092, B:42:0x0098, B:44:0x009e, B:46:0x00a8, B:47:0x00ab, B:49:0x00b9, B:51:0x00c1, B:53:0x00c7, B:55:0x00cd, B:57:0x00d7, B:58:0x00da, B:60:0x00e2, B:61:0x00e6, B:63:0x00ec, B:64:0x00ef, B:66:0x00f8, B:68:0x00fe, B:70:0x0104, B:73:0x010d, B:74:0x0110, B:76:0x0118, B:78:0x011e, B:80:0x0124, B:82:0x012d, B:83:0x0130, B:87:0x013c, B:89:0x0142, B:92:0x0149, B:93:0x014c, B:95:0x0152, B:97:0x0158, B:100:0x015f, B:101:0x0162, B:103:0x016a, B:104:0x016e, B:106:0x0176, B:112:0x0196, B:113:0x0199, B:115:0x01a1, B:116:0x01a5, B:118:0x01ab, B:119:0x01ae, B:121:0x01b6, B:122:0x01ba, B:124:0x01c0, B:125:0x01c3, B:127:0x01cb, B:128:0x01cf, B:130:0x01d5, B:131:0x01d8, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:137:0x01ed, B:139:0x01f5, B:144:0x0202, B:146:0x0208, B:147:0x020f, B:149:0x0217, B:151:0x021d, B:153:0x0223, B:155:0x0229, B:156:0x022c, B:158:0x0230, B:160:0x0238, B:162:0x023e, B:163:0x0241, B:165:0x0249, B:167:0x024f, B:22:0x0045, B:24:0x004b, B:26:0x0055), top: B:173:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2.BusinessExtra r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1727680ux1.LIZ(com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2$BusinessExtra, java.lang.String):void");
    }

    @JvmStatic
    public static void LIZJ(final Context context, final EnterChatParamsV2 params, Function1 function1) {
        AbstractC1727630uww abstractC1727630uww;
        Intrinsics.checkNotNullParameter(params, "params");
        PlatformAbility.LIZIZ.getPerfOpt().LJJIJIIJI().LJJIIZ();
        ImPerfMonitor.LIZJ.put(params, Long.valueOf(System.currentTimeMillis()));
        IMModuleTag iMModuleTag = IMModuleTag.ENTER_CHAT_ACTION;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("officiallyRealStartChatV2, type: ");
        sb.append(params.getType());
        sb.append(" singleUid: ");
        sb.append(params.getSingleUid());
        sb.append(" singleSecUid: ");
        sb.append(params.getSingleSecUid());
        sb.append(" conversationId: ");
        sb.append(params.getConversationId());
        sb.append(" spUid: ");
        sb.append(params.getSpUid());
        sb.append("threadInfo: ");
        sb.append(params.getThreadInfo());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ArrayList arrayList = new ArrayList();
        if (!Intrinsics.areEqual(String.valueOf(params.getType()), ChatRoomEnterType.TypeThread.getValue())) {
            arrayList.add(new AbstractC1727630uww(context, params) { // from class: X.0ux7
                {
                    Intrinsics.checkNotNullParameter(params, "enterChatParams");
                }

                public final C1835810xlQ LIZIZ(Context context2, FragmentManager fragmentManager) {
                    Integer halfContainerType;
                    List<Fragment> fragments = fragmentManager.getFragments();
                    Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                    for (Fragment fragment : fragments) {
                        if (fragment.isAdded()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("fragment:");
                            sb2.append(fragment);
                            String string = StringBuilderCache.release(sb2);
                            Intrinsics.checkNotNullParameter(string, "string");
                            IMLog.i(string);
                            if ((fragment instanceof RipsChatRoomFragment) && this.LIZIZ.getBusinessExtra().getNeedHalfScreen() && this.LIZIZ.getBusinessExtra().getClearOtherChatMode() == -1 && ((halfContainerType = this.LIZIZ.getBusinessExtra().getHalfContainerType()) == null || halfContainerType.intValue() != 1)) {
                                if (C1727850uxI.LIZIZ) {
                                    IMLog.e("ChatRoomFragmentUtil", "clearFragmentInCache");
                                    try {
                                        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                                        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                                        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("chat_room_fragment");
                                        if (fragmentFindFragmentByTag != null && !fragmentFindFragmentByTag.getUserVisibleHint()) {
                                            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                                            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                                            return null;
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.cha9", "clefrinca", "java/lang/Exception", ProfileManager.VERSION);
                                        String stackTraceString = Log.getStackTraceString(e);
                                        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                                        IMLog.LIZJ(stackTraceString);
                                    }
                                    return null;
                                }
                                RipsChatRoomFragment ripsChatRoomFragment = (RipsChatRoomFragment) fragment;
                                if (ripsChatRoomFragment.getSessionInfo().isInPadMode()) {
                                    ripsChatRoomFragment.w(false);
                                    return null;
                                }
                                C1727840uxH c1727840uxH = new C1727840uxH();
                                c1727840uxH.LJII = this.LIZIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("命中chat fragment 多实例，被禁止,  context is ");
                                sb3.append(context2);
                                c1727840uxH.LJ = StringBuilderCache.release(sb3);
                                c1727840uxH.LIZ = 700;
                                C1727720ux5.LIZ(c1727840uxH);
                                return c1727840uxH;
                            }
                            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                            C1835810xlQ c1835810xlQLIZIZ = LIZIZ(context2, childFragmentManager);
                            if (c1835810xlQLIZIZ != null) {
                                return c1835810xlQLIZIZ;
                            }
                        }
                    }
                    return null;
                }

                /* JADX WARN: Code restructure failed: missing block: B:18:0x0080, code lost:
                
                    if ((r7.LIZ instanceof com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity) == false) goto L23;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:30:0x00cf, code lost:
                
                    if (r1 != null) goto L31;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:39:0x0101, code lost:
                
                    if (kotlin.jvm.internal.Intrinsics.areEqual(java.lang.String.valueOf(r3.getType()), com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType.TypeFormatSingle.getValue()) == false) goto L21;
                 */
                /* JADX WARN: Removed duplicated region for block: B:38:0x00ef  */
                @Override // X.AbstractC1727630uww
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LIZ(X.C1727620uwv r8, kotlin.coroutines.Continuation<? super X.C1835810xlQ> r9) {
                    /*
                        Method dump skipped, instructions count: 266
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1727740ux7.LIZ(X.0uwv, kotlin.coroutines.Continuation):java.lang.Object");
                }
            });
        }
        arrayList.add(new AbstractC1727630uww(context, params) { // from class: X.0ux4
            {
                Intrinsics.checkNotNullParameter(params, "enterChatParams");
            }

            /* JADX WARN: Code restructure failed: missing block: B:46:0x00da, code lost:
            
                if (X.C1858710yMM.LIZIZ(r1.getBusinessExtra().getConsultRole()) != false) goto L47;
             */
            @Override // X.AbstractC1727630uww
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZ(X.C1727620uwv r9, kotlin.coroutines.Continuation<? super X.C1835810xlQ> r10) {
                /*
                    r8 = this;
                    com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r8.LIZIZ
                    int r0 = r0.getType()
                    java.lang.String r1 = java.lang.String.valueOf(r0)
                    com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType r0 = com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType.TypeGroup
                    java.lang.String r0 = r0.getValue()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    r2 = 100
                    r7 = 0
                    if (r0 == 0) goto L37
                    com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r8.LIZIZ
                    java.lang.String r0 = r0.getConversationId()
                    if (r0 == 0) goto L27
                    int r0 = r0.length()
                    if (r0 != 0) goto Ldc
                L27:
                    X.0uxH r1 = new X.0uxH
                    r1.<init>()
                    r1.LIZ = r2
                    java.lang.String r0 = "params: TypeGroup but cid is null"
                    r1.LIZJ = r0
                    com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r8.LIZIZ
                    r1.LJII = r0
                    return r1
                L37:
                    com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType r0 = com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType.TypeFriend
                    java.lang.String r0 = r0.getValue()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto La6
                    com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r8.LIZIZ
                    java.lang.String r0 = r0.getSingleUid()
                    if (r0 == 0) goto L52
                    int r0 = r0.length()
                    if (r0 == 0) goto L52
                    return r7
                L52:
                    com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r8.LIZIZ
                    java.lang.String r0 = r0.getConversationId()
                    long r5 = X.C1754620veT.LJ(r0)
                    com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r8.LIZIZ
                    java.lang.String r0 = r0.getConversationId()
                    if (r0 == 0) goto L79
                    int r0 = r0.length()
                    if (r0 == 0) goto L79
                    r3 = -1
                    int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                    if (r0 == 0) goto L79
                    com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r1 = r8.LIZIZ
                    java.lang.String r0 = java.lang.String.valueOf(r5)
                    r1.setSingleUid(r0)
                L79:
                    com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r8.LIZIZ
                    java.lang.String r0 = r0.getSingleUid()
                    if (r0 == 0) goto L87
                    int r0 = r0.length()
                    if (r0 != 0) goto La5
                L87:
                    com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r8.LIZIZ
                    java.lang.String r0 = r0.getSingleSecUid()
                    if (r0 == 0) goto L95
                    int r0 = r0.length()
                    if (r0 != 0) goto La5
                L95:
                    X.0uxH r1 = new X.0uxH
                    r1.<init>()
                    r1.LIZ = r2
                    java.lang.String r0 = "TypeFriend uid secUid are both empty! or cid to uid is invalid"
                    r1.LIZJ = r0
                    com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r8.LIZIZ
                    r1.LJII = r0
                    return r1
                La5:
                    return r7
                La6:
                    com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType r0 = com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType.TypeConsult
                    java.lang.String r0 = r0.getValue()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ldc
                    com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r1 = r8.LIZIZ
                    java.lang.String r0 = r1.getSpUid()
                    if (r0 == 0) goto Lc0
                    int r0 = r0.length()
                    if (r0 != 0) goto Ldc
                Lc0:
                    java.lang.String r0 = r1.getConversationId()
                    if (r0 == 0) goto Ldd
                    int r0 = r0.length()
                    if (r0 == 0) goto Ldd
                    int r0 = X.C1858710yMM.LIZ
                    com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2$BusinessExtra r0 = r1.getBusinessExtra()
                    int r0 = r0.getConsultRole()
                    boolean r0 = X.C1858710yMM.LIZIZ(r0)
                    if (r0 == 0) goto Ldd
                Ldc:
                    return r7
                Ldd:
                    X.0uxH r1 = new X.0uxH
                    r1.<init>()
                    r1.LIZ = r2
                    java.lang.String r0 = "params: TypeConsult spUid or cid mismatch"
                    r1.LIZJ = r0
                    com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r8.LIZIZ
                    r1.LJII = r0
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1727710ux4.LIZ(X.0uwv, kotlin.coroutines.Continuation):java.lang.Object");
            }
        });
        try {
            if (SettingsManager.getInstance().getBooleanValue("im_clear_same_conv_preload_data", true)) {
                arrayList.add(new AbstractC1727630uww(context, params) { // from class: X.0uwx
                    {
                        Intrinsics.checkNotNullParameter(params, "enterChatParams");
                    }

                    @Override // X.AbstractC1727630uww
                    public final Object LIZ(C1727620uwv c1727620uwv, Continuation<? super C1835810xlQ> continuation) {
                        String strLIZJ;
                        if (C1748690vUu.LIZ(this.LIZIZ.getConversationId())) {
                            strLIZJ = this.LIZIZ.getConversationId();
                        } else {
                            String singleUid = this.LIZIZ.getSingleUid();
                            if (singleUid == null) {
                                singleUid = "";
                            }
                            strLIZJ = C1754620veT.LIZJ(singleUid);
                        }
                        if (RipsChatRoomFragment.q.containsKey(strLIZJ) && strLIZJ != null) {
                            IMModuleTag iMModuleTag2 = ImPreloadHelper.LIZ;
                            ImPreloadHelper.LIZ(strLIZJ);
                            return null;
                        }
                        return null;
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.ims36", "isena", "java/lang/Throwable", ProfileManager.VERSION);
        }
        arrayList.add(new AbstractC1727630uww(context, params) { // from class: X.0uxE
            {
                Intrinsics.checkNotNullParameter(params, "enterChatParams");
            }

            @Override // X.AbstractC1727630uww
            public final Object LIZ(C1727620uwv c1727620uwv, Continuation<? super C1835810xlQ> continuation) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                if (platformAbility.getAccount().isLogin()) {
                    return null;
                }
                platformAbility.getAccount().LJ(this.LIZ, "chat", "CheckLoginInterceptorV2.process");
                C1727840uxH c1727840uxH = new C1727840uxH();
                c1727840uxH.LIZ = 400;
                c1727840uxH.LIZJ = "未登录";
                c1727840uxH.LJII = this.LIZIZ;
                return c1727840uxH;
            }
        });
        arrayList.add(new AbstractC1727630uww(context, params) { // from class: X.0uxG
            {
                Intrinsics.checkNotNullParameter(params, "enterChatParams");
            }

            @Override // X.AbstractC1727630uww
            public final Object LIZ(C1727620uwv c1727620uwv, Continuation<? super C1835810xlQ> continuation) {
                if (!ABIMLivePip.LIZ()) {
                    PlatformAbility.LIZIZ.getLive().dismissFloatWindow("enter_chat_cell");
                    return null;
                }
                return null;
            }
        });
        arrayList.add(new AbstractC1727630uww(context, params) { // from class: X.0uxF
            {
                Intrinsics.checkNotNullParameter(params, "enterChatParams");
            }

            @Override // X.AbstractC1727630uww
            public final Object LIZ(C1727620uwv c1727620uwv, Continuation<? super C1835810xlQ> continuation) {
                if (PlatformAbility.LIZIZ.getSecurityCompliance().isEnableShowTeenageTip()) {
                    C1727840uxH c1727840uxH = new C1727840uxH();
                    c1727840uxH.LIZ = LivePhotoEditExperiments.DEFAULT;
                    c1727840uxH.LIZJ = "未成年人模式";
                    c1727840uxH.LJII = this.LIZIZ;
                    return c1727840uxH;
                }
                return null;
            }
        });
        String strValueOf = String.valueOf(params.getType());
        ChatRoomEnterType chatRoomEnterType = ChatRoomEnterType.TypeThread;
        if (!Intrinsics.areEqual(strValueOf, chatRoomEnterType.getValue())) {
            arrayList.add(new AbstractC1727630uww(context, params) { // from class: X.0ux6
                {
                    Intrinsics.checkNotNullParameter(params, "enterChatParams");
                }

                public final C1727840uxH LIZIZ(Context context2, String str) {
                    C1727840uxH c1727840uxH = new C1727840uxH();
                    c1727840uxH.LIZ = 600;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("chat is already show in single mode, context is ");
                    sb2.append(context2);
                    sb2.append(" from is ");
                    sb2.append(str);
                    c1727840uxH.LIZJ = StringBuilderCache.release(sb2);
                    c1727840uxH.LJII = this.LIZIZ;
                    return c1727840uxH;
                }

                /* JADX WARN: Removed duplicated region for block: B:27:0x0055 A[PHI: r1
                  0x0055: PHI (r1v8 androidx.fragment.app.FragmentActivity) = (r1v7 androidx.fragment.app.FragmentActivity), (r1v12 androidx.fragment.app.FragmentActivity) binds: [B:26:0x0053, B:22:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.AbstractC1727630uww
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LIZ(X.C1727620uwv r5, kotlin.coroutines.Continuation<? super X.C1835810xlQ> r6) {
                    /*
                        r4 = this;
                        com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r4.LIZIZ
                        com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2$BusinessExtra r0 = r0.getBusinessExtra()
                        int r1 = r0.getClearOtherChatMode()
                        r0 = 2
                        r3 = 0
                        if (r1 == r0) goto Lf
                        return r3
                    Lf:
                        android.app.Activity r0 = X.C1728540uyP.LIZ()
                        boolean r0 = r0 instanceof com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity
                        if (r0 != 0) goto L7b
                        java.lang.ref.WeakReference<android.app.Activity> r0 = X.C1728540uyP.c
                        if (r0 == 0) goto L78
                        java.lang.Object r0 = r0.get()
                    L1f:
                        boolean r0 = r0 instanceof com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity
                        if (r0 != 0) goto L7b
                        android.content.Context r0 = r4.LIZ
                        boolean r0 = r0 instanceof com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity
                        if (r0 != 0) goto L7b
                        X.0vBy r2 = X.C579310Mh4.LIZJ()
                        android.content.Context r1 = r4.LIZ
                        boolean r0 = r1 instanceof android.app.Activity
                        if (r0 == 0) goto L76
                        android.app.Activity r1 = (android.app.Activity) r1
                    L35:
                        r2.getClass()
                        r0 = 0
                        boolean r0 = X.C1736950vBy.LJI(r1, r0, r0)
                        if (r0 != 0) goto L7b
                        android.content.Context r1 = r4.LIZ
                        boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
                        if (r0 == 0) goto L49
                        androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
                        if (r1 != 0) goto L55
                    L49:
                        android.app.Activity r1 = X.C1728540uyP.LIZ()
                        boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
                        if (r0 == 0) goto L7a
                        androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
                        if (r1 == 0) goto L7a
                    L55:
                        androidx.fragment.app.FragmentManager r1 = r1.getSupportFragmentManager()
                        if (r1 == 0) goto L7a
                        java.lang.String r0 = "half_chat_dialog_fragment"
                        androidx.fragment.app.Fragment r0 = r1.findFragmentByTag(r0)
                        if (r0 == 0) goto L7a
                        boolean r1 = r0.isVisible()
                        r0 = 1
                        if (r1 != r0) goto L7a
                        android.content.Context r1 = r4.LIZ
                        java.lang.String r0 = "half_chat_dialog_fragment visible"
                        X.0uxH r0 = r4.LIZIZ(r1, r0)
                        X.C1727720ux5.LIZ(r0)
                        return r0
                    L76:
                        r1 = r3
                        goto L35
                    L78:
                        r0 = r3
                        goto L1f
                    L7a:
                        return r3
                    L7b:
                        android.content.Context r1 = r4.LIZ
                        java.lang.String r0 = "inChatRoom"
                        X.0uxH r0 = r4.LIZIZ(r1, r0)
                        X.C1727720ux5.LIZ(r0)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1727730ux6.LIZ(X.0uwv, kotlin.coroutines.Continuation):java.lang.Object");
                }
            });
        }
        String strValueOf2 = String.valueOf(params.getType());
        if (Intrinsics.areEqual(strValueOf2, ChatRoomEnterType.TypeGroup.getValue())) {
            if (params.getBusinessExtra().getLocalGroupChatOnly()) {
                abstractC1727630uww = new AbstractC1727630uww(context, params) { // from class: X.0uwz
                    {
                        Intrinsics.checkNotNullParameter(params, "enterChatParams");
                    }

                    @Override // X.AbstractC1727630uww
                    public final Object LIZ(final C1727620uwv c1727620uwv, Continuation<? super C1835810xlQ> continuation) {
                        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                        C1723450uqC.LIZ().LJIIIZ(this.LIZIZ.getConversationId(), false, new IRequestListener<Conversation>() { // from class: X.0uxD
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                String statusMsg;
                                Continuation<C1835810xlQ> continuation2 = safeContinuation;
                                C1727840uxH c1727840uxH = new C1727840uxH();
                                C1727660uwz c1727660uwz = this;
                                c1727840uxH.LIZ = 300;
                                String statusMsg2 = null;
                                if (iMError != null && (statusMsg = iMError.getStatusMsg()) != null && statusMsg.length() != 0) {
                                    if (iMError != null) {
                                        statusMsg2 = iMError.getStatusMsg();
                                    }
                                } else {
                                    statusMsg2 = "本地群聊获取失败";
                                }
                                c1727840uxH.LIZJ = statusMsg2;
                                c1727840uxH.LJII = c1727660uwz.LIZIZ;
                                Result.m1866constructorimpl(c1727840uxH);
                                continuation2.resumeWith(c1727840uxH);
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(Conversation conversation) {
                                Conversation conversation2 = conversation;
                                if (conversation2 != null) {
                                    c1727620uwv.LIZLLL = conversation2;
                                    Continuation<C1835810xlQ> continuation2 = safeContinuation;
                                    Result.m1866constructorimpl(null);
                                    continuation2.resumeWith(null);
                                    return;
                                }
                                Continuation<C1835810xlQ> continuation3 = safeContinuation;
                                C1727840uxH c1727840uxH = new C1727840uxH();
                                C1727660uwz c1727660uwz = this;
                                c1727840uxH.LIZ = 302;
                                c1727840uxH.LIZJ = "本地群聊不存在";
                                c1727840uxH.LJII = c1727660uwz.LIZIZ;
                                Result.m1866constructorimpl(c1727840uxH);
                                continuation3.resumeWith(c1727840uxH);
                            }
                        });
                        Object orThrow = safeContinuation.getOrThrow();
                        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(continuation);
                        }
                        return orThrow;
                    }
                };
            } else {
                abstractC1727630uww = new AbstractC1727630uww(context, params) { // from class: X.0uwy
                    {
                        Intrinsics.checkNotNullParameter(params, "enterChatParams");
                    }

                    @Override // X.AbstractC1727630uww
                    public final Object LIZ(final C1727620uwv c1727620uwv, Continuation<? super C1835810xlQ> continuation) {
                        long jLongValue;
                        Long longOrNull;
                        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                        String conversationId = this.LIZIZ.getConversationId();
                        String conversationId2 = this.LIZIZ.getConversationId();
                        if (conversationId2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(conversationId2)) != null) {
                            jLongValue = longOrNull.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        c20433414qfLIZ.LJIIJ(IMEnum.ConversationType.GROUP_CHAT, jLongValue, new IRequestListener<Conversation>() { // from class: X.0ux8
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                String statusMsg;
                                Continuation<C1835810xlQ> continuation2 = safeContinuation;
                                C1727840uxH c1727840uxH = new C1727840uxH();
                                C1727650uwy c1727650uwy = this;
                                c1727840uxH.LIZ = 300;
                                String statusMsg2 = null;
                                if (iMError != null && (statusMsg = iMError.getStatusMsg()) != null && statusMsg.length() != 0) {
                                    if (iMError != null) {
                                        statusMsg2 = iMError.getStatusMsg();
                                    }
                                } else {
                                    statusMsg2 = "群聊获取失败";
                                }
                                c1727840uxH.LIZJ = statusMsg2;
                                c1727840uxH.LJII = c1727650uwy.LIZIZ;
                                if (iMError != null) {
                                    iMError.getLogId();
                                }
                                Result.m1866constructorimpl(c1727840uxH);
                                continuation2.resumeWith(c1727840uxH);
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(Conversation conversation) {
                                Conversation conversation2 = conversation;
                                if (conversation2 != null) {
                                    IMModuleTag iMModuleTag2 = IMModuleTag.ENTER_CHAT_ACTION;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("coreInfo:");
                                    sb2.append(conversation2.getCoreInfo());
                                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                                    c1727620uwv.LIZLLL = conversation2;
                                    Continuation<C1835810xlQ> continuation2 = safeContinuation;
                                    Result.m1866constructorimpl(null);
                                    continuation2.resumeWith(null);
                                    return;
                                }
                                Continuation<C1835810xlQ> continuation3 = safeContinuation;
                                C1727840uxH c1727840uxH = new C1727840uxH();
                                C1727650uwy c1727650uwy = this;
                                c1727840uxH.LIZ = 301;
                                c1727840uxH.LIZJ = "群聊不存在";
                                c1727840uxH.LJII = c1727650uwy.LIZIZ;
                                Result.m1866constructorimpl(c1727840uxH);
                                continuation3.resumeWith(c1727840uxH);
                            }
                        }, conversationId, ImThreadSetting.LIZ());
                        Object orThrow = safeContinuation.getOrThrow();
                        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(continuation);
                        }
                        return orThrow;
                    }
                };
            }
            arrayList.add(abstractC1727630uww);
            arrayList.add(new AbstractC1727630uww(context, params) { // from class: X.0uxC
                {
                    Intrinsics.checkNotNullParameter(params, "enterChatParams");
                }

                @Override // X.AbstractC1727630uww
                public final Object LIZ(C1727620uwv c1727620uwv, Continuation<? super C1835810xlQ> continuation) {
                    C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                    if (!c1838840xqJ.LIZJ().LJII(c1727620uwv.LIZLLL)) {
                        return null;
                    }
                    InterfaceC393790FPi interfaceC393790FPiQuit = c1838840xqJ.quit();
                    Context contextLIZJ = this.LIZ;
                    if (contextLIZJ == null) {
                        contextLIZJ = C1740710vI2.LIZJ();
                    }
                    String conversationId = this.LIZIZ.getConversationId();
                    SessionInfo sessionInfo = c1727620uwv.LJ;
                    boolean z = false;
                    if (sessionInfo != null && !sessionInfo.getLoadingByFragmentInFullScreen()) {
                        z = true;
                    }
                    interfaceC393790FPiQuit.LJFF(contextLIZJ, z, conversationId, null);
                    C1727840uxH c1727840uxH = new C1727840uxH();
                    c1727840uxH.LIZ = 303;
                    c1727840uxH.LIZJ = "群聊被封禁";
                    c1727840uxH.LJII = this.LIZIZ;
                    return c1727840uxH;
                }
            });
            arrayList.add(new CheckGroupKickoffInterceptorV2(context, params));
            arrayList.add(new CheckGroupDissolvedInterceptorV2(context, params));
        } else if (Intrinsics.areEqual(strValueOf2, ChatRoomEnterType.TypeConsult.getValue())) {
            arrayList.add(new AbstractC1727630uww(context, params) { // from class: X.0ux0
                {
                    Intrinsics.checkNotNullParameter(params, "enterChatParams");
                }

                /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
                @Override // X.AbstractC1727630uww
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LIZ(X.C1727620uwv r6, kotlin.coroutines.Continuation<? super X.C1835810xlQ> r7) {
                    /*
                        r5 = this;
                        kotlin.coroutines.SafeContinuation r3 = new kotlin.coroutines.SafeContinuation
                        kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r7)
                        r3.<init>(r0)
                        com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r5.LIZIZ
                        java.lang.String r0 = r0.getConversationId()
                        X.0uxA r2 = new X.0uxA
                        r2.<init>(r3, r5, r6)
                        if (r0 == 0) goto L6c
                        int r0 = r0.length()
                        if (r0 == 0) goto L6c
                        r0 = 0
                    L1d:
                        java.lang.String r4 = ""
                        if (r0 != 0) goto L5b
                        int r0 = X.C1858710yMM.LIZ
                        com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r5.LIZIZ
                        com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2$BusinessExtra r0 = r0.getBusinessExtra()
                        int r0 = r0.getConsultRole()
                        boolean r0 = X.C1858710yMM.LIZIZ(r0)
                        if (r0 == 0) goto L5b
                        com.ss.android.ugc.aweme.im.internal.IMessageListService r1 = X.C1754270vdu.LJI()
                        com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r5.LIZIZ
                        java.lang.String r0 = r0.getConversationId()
                        if (r0 == 0) goto L40
                        r4 = r0
                    L40:
                        com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r5.LIZIZ
                        com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2$BusinessExtra r0 = r0.getBusinessExtra()
                        int r0 = r0.getConsultRole()
                        r1.LJ(r4, r0, r2)
                    L4d:
                        java.lang.Object r1 = r3.getOrThrow()
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        if (r1 != r0) goto L5a
                        kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r7)
                    L5a:
                        return r1
                    L5b:
                        com.ss.android.ugc.aweme.im.internal.IMessageListService r1 = X.C1754270vdu.LJI()
                        com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r5.LIZIZ
                        java.lang.String r0 = r0.getSpUid()
                        if (r0 == 0) goto L68
                        r4 = r0
                    L68:
                        r1.LJIJJ(r4, r2)
                        goto L4d
                    L6c:
                        r0 = 1
                        goto L1d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1727670ux0.LIZ(X.0uwv, kotlin.coroutines.Continuation):java.lang.Object");
                }
            });
        } else if (Intrinsics.areEqual(strValueOf2, chatRoomEnterType.getValue())) {
            arrayList.add(new AbstractC1727630uww(context, params) { // from class: X.0ux2
                {
                    Intrinsics.checkNotNullParameter(params, "enterChatParams");
                }

                @Override // X.AbstractC1727630uww
                public final Object LIZ(C1727620uwv c1727620uwv, Continuation<? super C1835810xlQ> continuation) {
                    String conversationId = this.LIZIZ.getConversationId();
                    if (conversationId == null || conversationId.length() == 0) {
                        ThreadInfo threadInfo = this.LIZIZ.getThreadInfo();
                        if (threadInfo != null && threadInfo.isValid()) {
                            Long rootConversationShortId = threadInfo.getRootConversationShortId();
                            Long lSafeToLong = ExtKt.safeToLong(threadInfo.getRootMsgId());
                            if (lSafeToLong != null && rootConversationShortId != null) {
                                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                                long jLongValue = lSafeToLong.longValue();
                                String rootMessageClientId = threadInfo.getRootMsgClientId();
                                long jLongValue2 = rootConversationShortId.longValue();
                                c20433414qfLIZ.getClass();
                                Intrinsics.checkNotNullParameter(rootMessageClientId, "rootMessageClientId");
                                Conversation conversationLJIILJJIL = C20433614qh.LJ().LJIILJJIL(jLongValue, jLongValue2, rootMessageClientId);
                                Intrinsics.checkNotNullExpressionValue(conversationLJIILJJIL, "getOrCreateTempThread(...)");
                                this.LIZIZ.setConversationId(conversationLJIILJJIL.getConversationId());
                                return null;
                            }
                            return null;
                        }
                        IMModuleTag iMModuleTag2 = IMModuleTag.ENTER_CHAT_ACTION;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("threadChat, threadInfo = ");
                        sb2.append(threadInfo);
                        IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                        C1727840uxH c1727840uxH = new C1727840uxH();
                        c1727840uxH.LIZ = 101;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("threadInfo = ");
                        sb3.append(threadInfo);
                        c1727840uxH.LIZJ = StringBuilderCache.release(sb3);
                        c1727840uxH.LJII = this.LIZIZ;
                        return c1727840uxH;
                    }
                    return null;
                }
            });
            arrayList.add(new AbstractC1727630uww(context, params) { // from class: X.0uwz
                {
                    Intrinsics.checkNotNullParameter(params, "enterChatParams");
                }

                @Override // X.AbstractC1727630uww
                public final Object LIZ(final C1727620uwv c1727620uwv, Continuation<? super C1835810xlQ> continuation) {
                    final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                    C1723450uqC.LIZ().LJIIIZ(this.LIZIZ.getConversationId(), false, new IRequestListener<Conversation>() { // from class: X.0uxD
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            String statusMsg;
                            Continuation<C1835810xlQ> continuation2 = safeContinuation;
                            C1727840uxH c1727840uxH = new C1727840uxH();
                            C1727660uwz c1727660uwz = this;
                            c1727840uxH.LIZ = 300;
                            String statusMsg2 = null;
                            if (iMError != null && (statusMsg = iMError.getStatusMsg()) != null && statusMsg.length() != 0) {
                                if (iMError != null) {
                                    statusMsg2 = iMError.getStatusMsg();
                                }
                            } else {
                                statusMsg2 = "本地群聊获取失败";
                            }
                            c1727840uxH.LIZJ = statusMsg2;
                            c1727840uxH.LJII = c1727660uwz.LIZIZ;
                            Result.m1866constructorimpl(c1727840uxH);
                            continuation2.resumeWith(c1727840uxH);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Conversation conversation) {
                            Conversation conversation2 = conversation;
                            if (conversation2 != null) {
                                c1727620uwv.LIZLLL = conversation2;
                                Continuation<C1835810xlQ> continuation2 = safeContinuation;
                                Result.m1866constructorimpl(null);
                                continuation2.resumeWith(null);
                                return;
                            }
                            Continuation<C1835810xlQ> continuation3 = safeContinuation;
                            C1727840uxH c1727840uxH = new C1727840uxH();
                            C1727660uwz c1727660uwz = this;
                            c1727840uxH.LIZ = 302;
                            c1727840uxH.LIZJ = "本地群聊不存在";
                            c1727840uxH.LJII = c1727660uwz.LIZIZ;
                            Result.m1866constructorimpl(c1727840uxH);
                            continuation3.resumeWith(c1727840uxH);
                        }
                    });
                    Object orThrow = safeContinuation.getOrThrow();
                    if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(continuation);
                    }
                    return orThrow;
                }
            });
            arrayList.add(new AbstractC1727630uww(context, params) { // from class: X.0ux3
                {
                    Intrinsics.checkNotNullParameter(params, "enterChatParams");
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1727630uww
                public final Object LIZ(C1727620uwv c1727620uwv, Continuation<? super C1835810xlQ> continuation) {
                    T rootConversationShortId;
                    T tBoxLong;
                    final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    ThreadInfo threadInfo = this.LIZIZ.getThreadInfo();
                    if (threadInfo != null) {
                        rootConversationShortId = threadInfo.getRootConversationShortId();
                    } else {
                        rootConversationShortId = 0;
                    }
                    objectRef.element = rootConversationShortId;
                    if (rootConversationShortId == 0) {
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZIZ.getConversationId());
                        if (conversationLJII != null) {
                            tBoxLong = Boxing.boxLong(conversationLJII.getRootConversationShortId());
                        } else {
                            tBoxLong = 0;
                        }
                        objectRef.element = tBoxLong;
                    }
                    if (objectRef.element != 0) {
                        C1723450uqC.LIZ().LJIIJJI(((Number) objectRef.element).longValue(), new IRequestListener<Conversation>() { // from class: X.0ux9
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(Conversation conversation) {
                                if (conversation != null) {
                                    Continuation<C1835810xlQ> continuation2 = safeContinuation;
                                    Result.m1866constructorimpl(null);
                                    continuation2.resumeWith(null);
                                    return;
                                }
                                IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_ACTION, "chat doesn't exist!", null);
                                Continuation<C1835810xlQ> continuation3 = safeContinuation;
                                C1727840uxH c1727840uxH = new C1727840uxH();
                                C1727700ux3 c1727700ux3 = this;
                                c1727840uxH.LIZ = 301;
                                c1727840uxH.LIZJ = "父会话不存在";
                                c1727840uxH.LJII = c1727700ux3.LIZIZ;
                                Result.m1866constructorimpl(c1727840uxH);
                                continuation3.resumeWith(c1727840uxH);
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                String statusMsg;
                                IMModuleTag iMModuleTag2 = IMModuleTag.ENTER_CHAT_ACTION;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("threadChat, getConversationAsyncFull failed, rootConversationShortId = ");
                                sb2.append(objectRef.element);
                                sb2.append(", error = ");
                                sb2.append(iMError);
                                String statusMsg2 = null;
                                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                                Continuation<C1835810xlQ> continuation2 = safeContinuation;
                                C1727840uxH c1727840uxH = new C1727840uxH();
                                C1727700ux3 c1727700ux3 = this;
                                c1727840uxH.LIZ = 300;
                                if (iMError != null && (statusMsg = iMError.getStatusMsg()) != null && statusMsg.length() != 0) {
                                    if (iMError != null) {
                                        statusMsg2 = iMError.getStatusMsg();
                                    }
                                } else {
                                    statusMsg2 = "群聊获取失败";
                                }
                                c1727840uxH.LIZJ = statusMsg2;
                                c1727840uxH.LJII = c1727700ux3.LIZIZ;
                                if (iMError != null) {
                                    iMError.getLogId();
                                }
                                Result.m1866constructorimpl(c1727840uxH);
                                continuation2.resumeWith(c1727840uxH);
                            }
                        }, ((Long) objectRef.element).toString());
                    } else {
                        C1727840uxH c1727840uxH = new C1727840uxH();
                        c1727840uxH.LIZ = 101;
                        c1727840uxH.LIZJ = "父会话不存在";
                        c1727840uxH.LJII = this.LIZIZ;
                        Result.m1866constructorimpl(c1727840uxH);
                        safeContinuation.resumeWith(c1727840uxH);
                        IMModuleTag iMModuleTag2 = IMModuleTag.ENTER_CHAT_ACTION;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("threadChat, rootConversationShortId = null, cid = ");
                        sb2.append(this.LIZIZ.getConversationId());
                        sb2.append(", threadInfo = ");
                        sb2.append(this.LIZIZ.getThreadInfo());
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    }
                    Object orThrow = safeContinuation.getOrThrow();
                    if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(continuation);
                    }
                    return orThrow;
                }
            });
        } else {
            arrayList.add(new SingleChatUserInfoInterceptorV2(context, params));
            arrayList.add(new AbstractC1727630uww(context, params) { // from class: X.0uxB
                {
                    Intrinsics.checkNotNullParameter(params, "enterChatParams");
                }

                @Override // X.AbstractC1727630uww
                public final Object LIZ(C1727620uwv c1727620uwv, Continuation<? super C1835810xlQ> continuation) {
                    boolean z = false;
                    boolean zLJFF = IMUserExtKt.LJFF(c1727620uwv.LIZJ, false);
                    if (((FormatAdaptConfig) FormatIMConfigSetting.LIZIZ.getValue()).getForceChangeChatType() == 1 && zLJFF) {
                        this.LIZIZ.setType(ChatRoomEnterType.TypeFormatSingle.getIntValue());
                    }
                    if (this.LIZIZ.getType() == ChatRoomEnterType.TypeFormatSingle.getIntValue() || zLJFF) {
                        z = true;
                    }
                    if (!z || C1754270vdu.LJ().checkFormatImEnterSwitch()) {
                        return null;
                    }
                    C1727840uxH c1727840uxH = new C1727840uxH();
                    c1727840uxH.LIZ = 800;
                    c1727840uxH.LIZJ = "进入format开关关闭";
                    c1727840uxH.LJII = this.LIZIZ;
                    return c1727840uxH;
                }
            });
            DefaultFlavorService.LIZIZ().LJJJLZIJ();
        }
        arrayList.add(new AbstractC1727630uww(context, params) { // from class: X.0uwt
            {
                Intrinsics.checkNotNullParameter(params, "enterChatParams");
            }

            @Override // X.AbstractC1727630uww
            public final Object LIZ(C1727620uwv c1727620uwv, Continuation<? super C1835810xlQ> continuation) throws JSONException {
                boolean z;
                String conversationId;
                Boolean bool;
                int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation;
                User userLIZIZ;
                SessionInfo.Companion companion = SessionInfo.Companion;
                Context context2 = this.LIZ;
                EnterChatParamsV2 enterChatParamsV2 = this.LIZIZ;
                IMUser iMUser = c1727620uwv.LIZJ;
                Conversation conversation = c1727620uwv.LIZLLL;
                companion.getClass();
                SessionInfo sessionInfoLIZJ = SessionInfo.Companion.LIZJ(context2, enterChatParamsV2, iMUser, conversation);
                sessionInfoLIZJ.setSessionPageId(UUID.randomUUID().toString());
                if (this.LIZIZ.getBusinessExtra().getPreloadMsgSerialId() == null && !Intrinsics.areEqual(String.valueOf(this.LIZIZ.getType()), ChatRoomEnterType.TypeGroup.getValue()) && (userLIZIZ = C0FQE.LIZIZ()) != null && userLIZIZ.isSubscriptionPublisher() == 1) {
                    sessionInfoLIZJ.setPreloadMsgSerialId(ChatRoomActivity.c4(c1727620uwv.LIZLLL));
                }
                if (this.LIZIZ.getBusinessExtra().getNeedHalfScreen()) {
                    EnterChatParamsV2 enterChatParamsV22 = this.LIZIZ;
                    Activity activityLIZ = C1728540uyP.LIZ();
                    if (activityLIZ != null) {
                        if (enterChatParamsV22 == null || ((enterChatParamsV22.getBusinessExtra().getEnterFromEnum() != 11 && enterChatParamsV22.getBusinessExtra().getEnterFromEnum() != 30 && enterChatParamsV22.getBusinessExtra().getEnterFromEnum() != 34) || ((iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activityLIZ)) != 0 && iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != 6 && iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != 8))) {
                            String localClassName = activityLIZ.getLocalClassName();
                            if (!localClassName.contains("qrcode.view.ScanQRCodeActivityV2") && !localClassName.contains("com.android.ttcjpaysdk.ocr.activity.OCRScanActivity") && !localClassName.contains("enterprise.certification.UploadBusinessLicenseActivity") && !localClassName.contains("shootingphoto.ShootingPhotoActivity") && !localClassName.contains("ecommerce.im.record.ECommerceIMRecordActivity") && !localClassName.contains("ecommerce.ECommerceRecordActivity") && !localClassName.contains("DynamicVideoRecordActivity") && !localClassName.contains("closefriends.CloseFriendsActivity") && (!localClassName.contains("MomentActivity") || (enterChatParamsV22 != null && enterChatParamsV22.getBusinessExtra().getFastReplyRefInfo() != null))) {
                                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                                if (platformAbility.getDetailFeed().LJI(activityLIZ)) {
                                    Intent intent = activityLIZ.getIntent();
                                    platformAbility.getMoment().LJJIJ();
                                    if (intent.getBooleanExtra("is_cf", false)) {
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    z = false;
                }
                sessionInfoLIZJ.setLoadingByHalfScreen(z);
                sessionInfoLIZJ.setFromHalfScreen(sessionInfoLIZJ.getLoadingByHalfScreen());
                if (sessionInfoLIZJ.getLoadingByHalfScreen()) {
                    Integer halfContainerType = this.LIZIZ.getBusinessExtra().getHalfContainerType();
                    if ((halfContainerType == null || halfContainerType.intValue() != 1) && this.LIZIZ.getBusinessExtra().getClearOtherChatMode() != 1) {
                        Integer halfContainerType2 = this.LIZIZ.getBusinessExtra().getHalfContainerType();
                        if (halfContainerType2 != null && halfContainerType2.intValue() == 2) {
                            sessionInfoLIZJ.getExt().setLoadHalfByFragment(true);
                        }
                    } else {
                        sessionInfoLIZJ.getExt().setLoadHalfByFragment(false);
                    }
                }
                if (ImEnterChatFragmentExp.LIZIZ() && !PlatformAbility.LIZIZ.getPad().isFoldDevice() && !sessionInfoLIZJ.fromThirdShare() && !sessionInfoLIZJ.getExt().getEnterSelectChatMsgActivity() && !sessionInfoLIZJ.getLoadingByHalfScreen() && !ABImGlobalPlaneExp.LIZ()) {
                    if (sessionInfoLIZJ.isFormatChat()) {
                        int enterFrom = sessionInfoLIZJ.getEnterFrom();
                        if (enterFrom != 3 && enterFrom != 44 && enterFrom != 45) {
                            bool = Boolean.FALSE;
                        } else {
                            bool = Boolean.TRUE;
                        }
                        if (bool.booleanValue()) {
                            sessionInfoLIZJ.setLoadingByFragmentInFullScreen(true);
                            if (C1754270vdu.LJI().LIZ()) {
                                sessionInfoLIZJ.setInPadMode(true);
                            }
                        }
                    } else if (sessionInfoLIZJ.getEnterFrom() == 3 || (TextUtils.equals(sessionInfoLIZJ.getEnterFromForMob(), "message") && TextUtils.equals(sessionInfoLIZJ.getEnterMethodForMob(), "click_online_board_cell"))) {
                        sessionInfoLIZJ.setLoadingByFragmentInFullScreen(true);
                        if (C1754270vdu.LJI().LIZ()) {
                            sessionInfoLIZJ.setInPadMode(true);
                        }
                    }
                }
                ImPreloadHelper.LJIIIZ(sessionInfoLIZJ);
                if (AbIMPreloadWithRedDot.LIZ() && (conversationId = sessionInfoLIZJ.getConversationId()) != null) {
                    ComponentCallbacksC1715610udY componentCallbacksC1715610udY = ComponentCallbacksC1715610udY.a;
                    ComponentCallbacksC1715610udY.g = conversationId;
                    ComponentCallbacksC1715610udY.f.remove(conversationId);
                    ImTask.callInBackground("IMPreloadManager_enterChat", new ACallableS14S1000000_34(conversationId, 7));
                }
                c1727620uwv.LJ = sessionInfoLIZJ;
                return null;
            }
        });
        arrayList.add(new OpenChatInterceptorV2(context, params));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getUnconfined()), null, null, new EnterChatEngine$start$1(new C1727620uwv(arrayList, function1), null), 3, null);
    }

    @JvmStatic
    public static void LIZLLL(Context context, Bundle bundle, long j) {
        int iIntValue;
        int iIntValue2;
        String string;
        Integer intOrNull;
        Integer intOrNull2;
        IMModuleTag iMModuleTag = IMModuleTag.ENTER_CHAT_ACTION;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("routerOpenChat, extra: ");
        sb.append(bundle);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        String string2 = bundle.getString("type");
        Intrinsics.checkNotNull(string2);
        String string3 = bundle.getString("uid");
        String string4 = bundle.getString("secuid");
        String string5 = bundle.getString("cid");
        String string6 = bundle.getString("spuid");
        String string7 = bundle.getString("enter_from");
        String string8 = bundle.getString(MiPushMessage.KEY_EXTRA);
        boolean zAreEqual = Intrinsics.areEqual(bundle.getString("need_float_mode"), ProfileManager.VERSION);
        String string9 = bundle.getString("float_page_height");
        if (string9 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(string9)) != null) {
            iIntValue = intOrNull2.intValue();
        } else {
            iIntValue = -1;
        }
        boolean zAreEqual2 = Intrinsics.areEqual(bundle.getString("need_show_ad_report_btn"), ProfileManager.VERSION);
        boolean zAreEqual3 = Intrinsics.areEqual(bundle.getString("auto_full_mode_on_input"), ProfileManager.VERSION);
        String string10 = bundle.getString("clear_other_chat_mode");
        if (string10 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string10)) != null) {
            iIntValue2 = intOrNull.intValue();
        } else {
            iIntValue2 = -1;
        }
        String string11 = bundle.getString("ext");
        C0LKR c0lkr = new C0LKR(Integer.parseInt(string2));
        c0lkr.LIZIZ = string3;
        c0lkr.LIZJ = string4;
        c0lkr.LIZLLL = string5;
        c0lkr.LJFF = string6;
        c0lkr.LJI = string7;
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        ChatRoomEnterAction.Companion.getClass();
        LIZIZ(businessExtra, zAreEqual, iIntValue, zAreEqual3, zAreEqual2, iIntValue2, string8, string11);
        LIZ(businessExtra, string8);
        c0lkr.LJIIIIZZ = businessExtra;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("type");
        linkedHashSet.add("uid");
        linkedHashSet.add("secuid");
        linkedHashSet.add("cid");
        linkedHashSet.add("need_float_mode");
        linkedHashSet.add("float_page_height");
        linkedHashSet.add("need_show_ad_report_btn");
        linkedHashSet.add("auto_full_mode_on_input");
        linkedHashSet.add("enter_from");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> setKeySet = bundle.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        for (String str : setKeySet) {
            if (!linkedHashSet.contains(str) && (string = bundle.getString(str)) != null) {
                linkedHashMap.put(str, string);
            }
        }
        c0lkr.LIZIZ(linkedHashMap);
        EnterChatParamsV2 enterChatParamsV2LIZ = c0lkr.LIZ();
        LIZJ(context, enterChatParamsV2LIZ, null);
        ImPerfMonitor.LJIILJJIL(j, enterChatParamsV2LIZ, "routerOpenChat");
    }

    public static void LIZIZ(EnterChatParamsV2.BusinessExtra businessExtra, boolean z, int i, boolean z2, boolean z3, int i2, String str, String str2) {
        businessExtra.setNeedHalfScreen(z);
        businessExtra.setHalfScreenHeightPx(i);
        businessExtra.setAutoFullModeOnInput(z2);
        businessExtra.setNeedShowAdReportBtn(z3);
        businessExtra.setClearOtherChatMode(i2);
        if (str == null) {
            str = "";
        }
        businessExtra.setExtraJson(str);
        if (str2 != null && str2.length() != 0) {
            businessExtra.setExt(str2);
        }
    }
}
