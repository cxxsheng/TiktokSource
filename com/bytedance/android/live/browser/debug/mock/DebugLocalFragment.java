package com.bytedance.android.live.browser.debug.mock;

import X.C0XNL;
import X.C1740906l2;
import X.C1741606l9;
import X.C941030aUE;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.api.SendLarkInterface;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class DebugLocalFragment extends BaseDialogFragment {
    public static final C1741606l9 Companion = new Object() { // from class: X.06l9
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    @Override // com.bytedance.android.live.browser.debug.mock.BaseDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/browser/debug/mock/DebugLocalFragment";
    }

    @Override // com.bytedance.android.live.browser.debug.mock.BaseDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DebugLocalFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void updateDebugText(Uri originUri) {
        Uri EMPTY;
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        TextView textView = (TextView) _$_findCachedViewById(R.id.fsh);
        String ipStr = ((EditText) _$_findCachedViewById(R.id.hgi)).getText().toString();
        Intrinsics.checkNotNullParameter(ipStr, "ipStr");
        if (!new Regex("(http://)?([0-9]+)\\.([0-9]+)\\.([0-9]+)\\.([0-9]+):\\d+").matches(ipStr)) {
            EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        } else {
            Uri uri = Uri.parse(originUri.getQueryParameter("url"));
            if (!StringsKt__StringsJVMKt.startsWith$default(ipStr, "http://", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("http://");
                sb.append(ipStr);
                ipStr = StringBuilderCache.release(sb);
            }
            Uri uriBuild = Uri.parse(ipStr);
            String path = uriBuild.getPath();
            if (path != null && path.length() == 0) {
                Uri.Builder builderBuildUpon = uriBuild.buildUpon();
                String path2 = uri.getPath();
                if (path2 == null) {
                    path2 = "";
                }
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) path2, "pages", 0, false, 6, (Object) null);
                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) path2, "template.js", 0, false, 6, (Object) null);
                if (iIndexOf$default >= 0 && iIndexOf$default2 >= 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("/dist/");
                    String strSubstring = path2.substring(iIndexOf$default, iIndexOf$default2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb2.append(strSubstring);
                    sb2.append("template.js");
                    path2 = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("createDebugPath error: ");
                    sb3.append(path2);
                    sb3.append(" not contains pages or template.js,use ");
                    sb3.append(path2);
                    ToastUtil.showDebugToast(StringBuilderCache.release(sb3));
                }
                uriBuild = builderBuildUpon.path(path2).build();
            }
            Uri.Builder builderBuildUpon2 = uri.buildUpon();
            String scheme = uriBuild.getScheme();
            if (scheme != null && scheme.length() > 0) {
                builderBuildUpon2.scheme(scheme);
            }
            String authority = uriBuild.getAuthority();
            if (authority != null && authority.length() > 0) {
                builderBuildUpon2.encodedAuthority(authority);
            }
            String path3 = uriBuild.getPath();
            if (path3 != null && path3.length() > 0) {
                builderBuildUpon2.path(path3);
            }
            String string = builderBuildUpon2.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            EMPTY = C1740906l2.LIZIZ(originUri, string);
        }
        textView.setText(EMPTY.toString());
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Object obj;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        final Uri uri = null;
        if (arguments != null) {
            obj = arguments.get("ARG_ORIGIN_URI");
        } else {
            obj = null;
        }
        if (obj instanceof Uri) {
            uri = (Uri) obj;
        }
        if (uri != null) {
            ((TextView) _$_findCachedViewById(R.id.sqt)).setText(uri.toString());
        }
        ((TextView) _$_findCachedViewById(R.id.hgi)).addTextChangedListener(new TextWatcher() { // from class: X.06li
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                int i4;
                View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.hgi);
                String ipStr = ((EditText) this.a._$_findCachedViewById(R.id.hgi)).getText().toString();
                Intrinsics.checkNotNullParameter(ipStr, "ipStr");
                if (new Regex("(http://)?([0-9]+)\\.([0-9]+)\\.([0-9]+)\\.([0-9]+):\\d+").matches(ipStr)) {
                    i4 = R.color.white;
                } else {
                    i4 = R.color.__res_0x7f0611e8;
                }
                view_$_findCachedViewById.setBackgroundResource(i4);
                Uri uri2 = uri;
                if (uri2 != null) {
                    this.a.updateDebugText(uri2);
                }
                PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_LYNX_DEBUG_PAGE_IP_PORT;
                String string = ((EditText) this.a._$_findCachedViewById(R.id.hgi)).getText().toString();
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, string);
            }
        });
        PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_LYNX_DEBUG_PAGE_IP_PORT;
        String strLIZ = pluginProperty.LIZ();
        if (strLIZ != null && strLIZ.length() > 0) {
            ((TextView) _$_findCachedViewById(R.id.hgi)).setText(pluginProperty.LIZ());
            if (uri != null) {
                updateDebugText(uri);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.skd), new ACListenerS41S0100000_3(this, 29));
        Context context = getContext();
        if (context != null) {
            TextView textView = (TextView) _$_findCachedViewById(R.id._3t_res_0x7f0a04fc);
            String str = "sslocal";
            String str2 = (String) MapsKt__MapsKt.mapOf(TuplesKt.to("com.bytedance.android.ttlivesdk_douyin", "snssdk1234"), TuplesKt.to("com.bytedance.android.ttlivesdk_dylite", "snssdk1234"), TuplesKt.to("com.bytedance.android.ttlivesdk_huoshan", "snssdk1234"), TuplesKt.to("com.bytedance.android.ttlivesdk_newhotsoon", "snssdk1234"), TuplesKt.to("com.ss.android.ugc.aweme", "sslocal")).get(context.getPackageName());
            if (str2 != null) {
                str = str2;
            }
            textView.setText(str);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.e8f), new ACListenerS41S0100000_3(this, 30));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.sqt), new View.OnTouchListener() { // from class: X.06lj
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        return false;
                    }
                    view2.getParent().requestDisallowInterceptTouchEvent(false);
                    return false;
                }
                view2.getParent().requestDisallowInterceptTouchEvent(true);
                return false;
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.fsh), new View.OnTouchListener() { // from class: X.06lk
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        return false;
                    }
                    view2.getParent().requestDisallowInterceptTouchEvent(false);
                    return false;
                }
                view2.getParent().requestDisallowInterceptTouchEvent(true);
                return false;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.xto), new View.OnClickListener() { // from class: com.bytedance.android.live.browser.debug.mock.DebugLocalFragment.onViewCreated.9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass9.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass9 anonymousClass9, View view2) {
                anonymousClass9.getClass();
                final EditText editText = new EditText(view2.getContext());
                PluginProperty<String> pluginProperty2 = LivePluginProperties.LYNX_HISTORY_SEND_TO_USER;
                String strLIZ2 = pluginProperty2.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ2, "getValue(...)");
                if (strLIZ2.length() > 0) {
                    editText.setText(pluginProperty2.LIZ());
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(view2.getContext());
                builder.setTitle("输入邮箱前缀(yangxiaodong.06)");
                builder.setView(editText);
                builder.setNegativeButton("Cancel", (DialogInterface.OnClickListener) null);
                final DebugLocalFragment debugLocalFragment = DebugLocalFragment.this;
                builder.setPositiveButton("Ok", new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.browser.debug.mock.DebugLocalFragment.onViewCreated.9.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialog, int i) throws JSONException {
                        Observable<C941030aUE<Object>> observableSubscribeOn;
                        Observable<C941030aUE<Object>> observableObserveOn;
                        Intrinsics.checkNotNullParameter(dialog, "dialog");
                        if (editText.getText().toString().length() == 0) {
                            ToastUtil.centerToast("邮箱为空");
                            return;
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("email", editText.getText().toString());
                        jSONObject.put("msg", ((EditText) debugLocalFragment._$_findCachedViewById(R.id.fsh)).getText().toString());
                        jSONObject.put("msg_title", "本地url");
                        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("Content-Type, application/json"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
                        Observable<C941030aUE<Object>> observablePostLarkMessage = ((SendLarkInterface) LiveClient.get().getService(SendLarkInterface.class)).postLarkMessage("https://cloudapi.bytedance.net/faas/services/tt41066dui1tz32x31/invoke/sendMessageToUser", requestBodyCreate);
                        if (observablePostLarkMessage != null && (observableSubscribeOn = observablePostLarkMessage.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                            observableObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(dialog, 747), 325), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(dialog, 748), 325));
                        }
                    }
                });
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShowX(builder);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + anonymousClass9.toString() + ',' + view2.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.deb.moc.DebugLocalFragment$onViewCreated$9", "com_bytedance_android_live_browser_debug_mock_DebugLocalFragment$onViewCreated$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        getBottomSheetSlideProcessor().LIZIZ();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d127e, viewGroup, false);
    }
}
