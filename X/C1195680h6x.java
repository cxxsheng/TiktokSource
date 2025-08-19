package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.result.lynx.LynxPhotoSearchResultFragmentWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0h6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195680h6x extends FrameLayout {
    public final LynxPhotoSearchResultFragmentWrapper a;
    public Integer b;
    public boolean c;
    public boolean d;
    public String e;
    public final String f;
    public Function2<? super Float, ? super Float, Unit> g;
    public float h;
    public float i;

    public final void setScroll(Function2<? super Float, ? super Float, Unit> onScroll) {
        Intrinsics.checkNotNullParameter(onScroll, "onScroll");
        this.g = onScroll;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1195680h6x(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LynxPhotoSearchResultFragmentWrapper();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d27c1, this, true);
        this.f = "__lynx_val__";
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.ly.lyn72", "com_ss_android_ugc_aweme_search_vision_result_lynx_LynxPhotoSearchResultView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIndex(Integer num) {
        if (num != null) {
            final int iIntValue = num.intValue();
            this.b = Integer.valueOf(iIntValue);
            if (this.d) {
                SearchTool.LJIILJJIL(new Runnable() { // from class: X.0h6t
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LynxPhotoSearchResultFragmentWrapper lynxPhotoSearchResultFragmentWrapper = this.a.a;
                        int i = iIntValue;
                        C1195630h6s c1195630h6s = lynxPhotoSearchResultFragmentWrapper.e;
                        if (c1195630h6s != null) {
                            c1195630h6s.a.setValue(Integer.valueOf(i));
                        }
                    }
                });
            } else if (this.c) {
                SearchTool.LJIILJJIL(new RunnableC1195660h6v(this));
            } else {
                ThreadUtils.LIZJ(50L, new Runnable() { // from class: X.0h6w
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1195680h6x c1195680h6x = this.a;
                        if (!c1195680h6x.d) {
                            SearchTool.LJIILJJIL(new RunnableC1195660h6v(c1195680h6x));
                        }
                    }
                });
            }
        }
    }

    public final JavaOnlyMap LIZ(JavaOnlyMap javaOnlyMap) {
        for (Map.Entry<String, Object> entry : javaOnlyMap.entrySet()) {
            if (entry.getValue() instanceof JavaOnlyMap) {
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.lynx.react.bridge.JavaOnlyMap");
                JavaOnlyMap javaOnlyMap2 = (JavaOnlyMap) value;
                if (javaOnlyMap2.containsKey(this.f)) {
                    javaOnlyMap.put(entry.getKey(), javaOnlyMap2.get(this.f));
                } else {
                    String key = entry.getKey();
                    LIZ(javaOnlyMap2);
                    javaOnlyMap.put(key, javaOnlyMap2);
                }
            } else {
                javaOnlyMap.put(entry.getKey(), entry.getValue());
            }
        }
        return javaOnlyMap;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        if (zDispatchTouchEvent) {
            int action = ev.getAction();
            if (action == 0) {
                this.h = ev.getRawY();
            } else if (action == 2) {
                float rawY = ev.getRawY() - this.h;
                this.i += (-1.0f) * rawY;
                Function2<? super Float, ? super Float, Unit> function2 = this.g;
                if (function2 != null) {
                    function2.invoke(Float.valueOf(-rawY), Float.valueOf(this.i));
                }
                this.h = ev.getRawY();
                return zDispatchTouchEvent;
            }
        }
        return zDispatchTouchEvent;
    }

    public final void setParam(ReadableMap readableMap) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        ReadableMap map;
        String string7;
        ArrayList<Object> arrayList;
        ArrayList<Object> arrayList2;
        ReadableArray array;
        ReadableArray array2;
        if (this.d) {
            return;
        }
        PhotoEnterModel photoEnterModel = new PhotoEnterModel();
        ArrayList<Object> arrayList3 = null;
        if (readableMap != null) {
            string = readableMap.getString("enter_from");
        } else {
            string = null;
        }
        photoEnterModel.setEnterFrom(string);
        if (readableMap != null) {
            string2 = readableMap.getString("enter_from_second");
        } else {
            string2 = null;
        }
        photoEnterModel.setEnterFromSecond(string2);
        if (readableMap != null) {
            string3 = readableMap.getString("room_id");
        } else {
            string3 = null;
        }
        photoEnterModel.setRoomId(string3);
        if (readableMap != null) {
            string4 = readableMap.getString("search_entrance");
        } else {
            string4 = null;
        }
        photoEnterModel.setSearchEntrance(string4);
        if (readableMap != null) {
            string5 = readableMap.getString("search_channel");
        } else {
            string5 = null;
        }
        photoEnterModel.setSearchChannel(string5);
        if (readableMap != null) {
            string6 = readableMap.getString("uri");
        } else {
            string6 = null;
        }
        photoEnterModel.setSearchImageUrl(string6);
        photoEnterModel.setEnterMethod(photoEnterModel.getSearchEntrance());
        photoEnterModel.setSearchEnterFrom(photoEnterModel.getEnterFrom());
        this.a.l = photoEnterModel.getSearchImageUrl();
        if (readableMap != null) {
            map = readableMap.getMap(MiPushMessage.KEY_EXTRA);
        } else {
            map = null;
        }
        if (map instanceof JavaOnlyMap) {
            JavaOnlyMap javaOnlyMap = (JavaOnlyMap) map;
            LIZ(javaOnlyMap);
            photoEnterModel.setLynxExtra(GsonUtil.toJson(javaOnlyMap));
            String lynxExtra = photoEnterModel.getLynxExtra();
            if (lynxExtra != null) {
                try {
                    photoEnterModel.setAuthorId(new JSONObject(lynxExtra).optString("author_id"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.ly.lyn72", "separ", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        if (readableMap != null) {
            string7 = readableMap.getString("dialog_tag");
            if (string7 == null) {
                string7 = readableMap.getString("tag");
            }
        } else {
            string7 = null;
        }
        this.e = string7;
        LynxPhotoSearchResultFragmentWrapper lynxPhotoSearchResultFragmentWrapper = this.a;
        if (lynxPhotoSearchResultFragmentWrapper != null) {
            lynxPhotoSearchResultFragmentWrapper.h = photoEnterModel;
        }
        if (readableMap != null && (array2 = readableMap.getArray("detection_list")) != null) {
            arrayList = array2.toArrayList();
        } else {
            arrayList = null;
        }
        if (!(arrayList instanceof List)) {
            arrayList = null;
        }
        LynxPhotoSearchResultFragmentWrapper lynxPhotoSearchResultFragmentWrapper2 = this.a;
        if (lynxPhotoSearchResultFragmentWrapper2 != null) {
            lynxPhotoSearchResultFragmentWrapper2.j = arrayList;
        }
        if (readableMap != null && (array = readableMap.getArray("addition")) != null) {
            arrayList2 = array.toArrayList();
        } else {
            arrayList2 = null;
        }
        if (arrayList2 instanceof List) {
            arrayList3 = arrayList2;
        }
        this.a.k = arrayList3;
        this.c = true;
    }
}
