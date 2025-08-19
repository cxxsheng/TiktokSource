package X;

import O.O;
import Y.ACListenerS40S0100000_2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0M8B, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M8B extends Fragment implements SceneInterface {
    public C0M88 d;
    public Map<Integer, View> c = new LinkedHashMap();
    public final int e = 1;
    public final int f = 2;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/test/test_pressure/view/fragment/BuildMessagesFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BuildMessagesFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.d = (C0M88) ViewModelProviders.of(activity).get(C0M88.class);
        }
        ((TextView) _$_findCachedViewById(R.id._0cf_res_0x7f0aabc6)).addTextChangedListener(new TextWatcher() { // from class: X.0M8C
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) throws NumberFormatException {
                MutableLiveData<Integer> mutableLiveData;
                C0M88 c0m88 = this.a.d;
                if (c0m88 != null && (mutableLiveData = c0m88.d) != null) {
                    int i = 0;
                    if (editable != null) {
                        i = Integer.parseInt(editable.toString());
                    }
                    mutableLiveData.postValue(Integer.valueOf(i));
                }
            }
        });
        ((TextView) _$_findCachedViewById(R.id._0ce_res_0x7f0aabc5)).addTextChangedListener(new TextWatcher() { // from class: X.0M8H
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                MutableLiveData<String> mutableLiveData;
                String string;
                C0M88 c0m88 = this.a.d;
                if (c0m88 != null && (mutableLiveData = c0m88.h) != null) {
                    if (editable != null) {
                        string = editable.toString();
                    } else {
                        string = "";
                    }
                    mutableLiveData.postValue(string);
                }
            }
        });
        ((TextView) _$_findCachedViewById(R.id.lg5)).addTextChangedListener(new TextWatcher() { // from class: X.0M8D
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) throws NumberFormatException {
                MutableLiveData<Integer> mutableLiveData;
                C0M88 c0m88 = this.a.d;
                if (c0m88 != null && (mutableLiveData = c0m88.e) != null) {
                    int i = 0;
                    if (editable != null) {
                        i = Integer.parseInt(editable.toString());
                    }
                    mutableLiveData.postValue(Integer.valueOf(i));
                }
            }
        });
        ((TextView) _$_findCachedViewById(R.id._4gt_res_0x7f0ac5bc)).addTextChangedListener(new TextWatcher() { // from class: X.0M8E
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) throws NumberFormatException {
                MutableLiveData<Integer> mutableLiveData;
                C0M88 c0m88 = this.a.d;
                if (c0m88 != null && (mutableLiveData = c0m88.f) != null) {
                    int i = 0;
                    if (editable != null) {
                        i = Integer.parseInt(editable.toString());
                    }
                    mutableLiveData.postValue(Integer.valueOf(i));
                }
            }
        });
        ((TextView) _$_findCachedViewById(R.id.hlw)).addTextChangedListener(new TextWatcher() { // from class: X.0M8J
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) throws NumberFormatException {
                if (editable != null) {
                    Integer.parseInt(editable.toString());
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.lho), new ACListenerS40S0100000_2(this, 2974));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._4jb_res_0x7f0ac622), new ACListenerS40S0100000_2(this, 2975));
        ((TextView) _$_findCachedViewById(R.id.yru)).addTextChangedListener(new TextWatcher() { // from class: X.0M8F
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) throws NumberFormatException {
                MutableLiveData<Integer> mutableLiveData;
                C0M88 c0m88 = this.a.d;
                if (c0m88 != null && (mutableLiveData = c0m88.g) != null) {
                    int i = 0;
                    if (editable != null) {
                        i = Integer.parseInt(editable.toString());
                    }
                    mutableLiveData.postValue(Integer.valueOf(i));
                }
            }
        });
        ((TextView) _$_findCachedViewById(R.id.yrv)).addTextChangedListener(new TextWatcher() { // from class: X.0M8G
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) throws NumberFormatException {
                MutableLiveData<Integer> mutableLiveData;
                C0M88 c0m88 = this.a.d;
                if (c0m88 != null && (mutableLiveData = c0m88.k) != null) {
                    int i = 0;
                    if (editable != null) {
                        i = Integer.parseInt(editable.toString());
                    }
                    mutableLiveData.postValue(Integer.valueOf(i));
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d17f5, viewGroup, false);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0MCJ] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0MCJ] */
    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        MutableLiveData<MediaModel> mutableLiveData;
        Uri data2;
        MutableLiveData<MediaModel> mutableLiveData2;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == this.e) {
            if (intent != null && (data2 = intent.getData()) != null) {
                Context contextLIZJ = C1740710vI2.LIZJ();
                Intrinsics.checkNotNullExpressionValue(contextLIZJ, "app(...)");
                final ContentResolver contentResolver = contextLIZJ.getContentResolver();
                Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
                Cursor cursorLIZIZ = new Object(contentResolver) { // from class: X.0MCJ
                    public static final /* synthetic */ int LIZIZ = 0;
                    public final ContentResolver LIZ;

                    {
                        Intrinsics.checkNotNullParameter(contentResolver, "resolver");
                        this.LIZ = contentResolver;
                    }

                    public static boolean LIZ(String str, List list) {
                        if (str == null) {
                            return false;
                        }
                        int iHashCode = str.hashCode();
                        if (iHashCode != 3343) {
                            if (iHashCode != 3484) {
                                if (iHashCode != 96673) {
                                    if (iHashCode != 3418016) {
                                        if (iHashCode != 3620012 || !str.equals("vivo")) {
                                            return false;
                                        }
                                        return ((Boolean) C0MCK.LJFF.getValue()).booleanValue();
                                    }
                                    if (!str.equals("oppo")) {
                                        return false;
                                    }
                                    return ((Boolean) C0MCK.LJ.getValue()).booleanValue();
                                }
                                if (!str.equals("all")) {
                                    return false;
                                }
                                return true;
                            }
                            if (!str.equals("mi")) {
                                return false;
                            }
                            Lazy lazy = C0MCK.LIZ;
                            if (!((Boolean) C0MCK.LIZ.getValue()).booleanValue()) {
                                return false;
                            }
                            if (list != null && !list.isEmpty() && !list.contains(C0MCK.LIZIZ.getValue())) {
                                return false;
                            }
                            return true;
                        }
                        if (!str.equals("hw")) {
                            return false;
                        }
                        Lazy lazy2 = C0MCK.LIZ;
                        if (!((Boolean) C0MCK.LIZJ.getValue()).booleanValue()) {
                            return false;
                        }
                        if (list != null && !list.isEmpty() && !list.contains(C0MCK.LIZLLL.getValue())) {
                            return false;
                        }
                        return true;
                    }

                    public final Cursor LIZIZ(Uri uri, String[] strArr) {
                        boolean z;
                        boolean z2;
                        C319680CYh next;
                        boolean z3;
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        ContentResolver contentResolver2 = this.LIZ;
                        String strRemovePrefix = null;
                        try {
                            C358201Kn c358201Kn = (C358201Kn) C352001Id.LIZ.getValue();
                            if (c358201Kn == null || !c358201Kn.LIZ()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                List<C319680CYh> listLIZIZ = c358201Kn.LIZIZ();
                                if (listLIZIZ == null || listLIZIZ.isEmpty()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!z2) {
                                    Iterator<C319680CYh> it = c358201Kn.LIZIZ().iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            if (next.LIZJ() && LIZ(next.LIZ(), next.LJ())) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    if (next != null) {
                                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                                        List<String> listLIZIZ2 = next.LIZIZ();
                                        if (listLIZIZ2 != null) {
                                            linkedHashSet.addAll(listLIZIZ2);
                                        }
                                        List<String> listLIZLLL = next.LIZLLL();
                                        if (listLIZLLL != null) {
                                            linkedHashSet.addAll(listLIZLLL);
                                        }
                                        if (!linkedHashSet.isEmpty()) {
                                            String strC = "";
                                            Iterator it2 = linkedHashSet.iterator();
                                            while (it2.hasNext()) {
                                                String str = (String) it2.next();
                                                if (str.length() <= 0) {
                                                    z3 = false;
                                                } else {
                                                    z3 = true;
                                                }
                                                if (z3) {
                                                    new StringBuilder();
                                                    strC = O.C(strC, " AND _data not like '%", str, "%'");
                                                }
                                            }
                                            strRemovePrefix = StringsKt__StringsKt.removePrefix(strC, (CharSequence) " AND ");
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro15.con116", "mod3sel3", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            CrashlyticsWrapper.logException(th);
                        }
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver2, uri, strArr, strRemovePrefix, null, null);
                    }
                }.LIZIZ(data2, C0M8I.LIZIZ);
                if (cursorLIZIZ != null && cursorLIZIZ.moveToFirst()) {
                    MediaModel mediaModel = new MediaModel(cursorLIZIZ.getLong(0));
                    mediaModel.setType(0);
                    mediaModel.setFilePath(cursorLIZIZ.getString(1));
                    mediaModel.setDate(cursorLIZIZ.getLong(2));
                    mediaModel.setDateModify(cursorLIZIZ.getLong(3));
                    mediaModel.setWidth(cursorLIZIZ.getInt(4));
                    mediaModel.setHeight(cursorLIZIZ.getInt(5));
                    mediaModel.setMimeType(cursorLIZIZ.getString(6));
                    mediaModel.setThumbnail(cursorLIZIZ.getString(7));
                    mediaModel.setFileSize(cursorLIZIZ.getLong(8));
                    C0M88 c0m88 = this.d;
                    if (c0m88 != null && (mutableLiveData2 = c0m88.i) != null) {
                        mutableLiveData2.postValue(mediaModel);
                    }
                    C1745020vOz.LJIIIIZZ(getContext(), "你已选择一张图片", 0, 12);
                    ((TextView) _$_findCachedViewById(R.id.lho)).setHint("你已选择一张图片");
                }
            }
        } else if (i == this.f && intent != null && (data = intent.getData()) != null) {
            Context contextLIZJ2 = C1740710vI2.LIZJ();
            Intrinsics.checkNotNullExpressionValue(contextLIZJ2, "app(...)");
            final ContentResolver contentResolver2 = contextLIZJ2.getContentResolver();
            Intrinsics.checkNotNullExpressionValue(contentResolver2, "getContentResolver(...)");
            Cursor cursorLIZIZ2 = new Object(contentResolver2) { // from class: X.0MCJ
                public static final /* synthetic */ int LIZIZ = 0;
                public final ContentResolver LIZ;

                {
                    Intrinsics.checkNotNullParameter(contentResolver2, "resolver");
                    this.LIZ = contentResolver2;
                }

                public static boolean LIZ(String str, List list) {
                    if (str == null) {
                        return false;
                    }
                    int iHashCode = str.hashCode();
                    if (iHashCode != 3343) {
                        if (iHashCode != 3484) {
                            if (iHashCode != 96673) {
                                if (iHashCode != 3418016) {
                                    if (iHashCode != 3620012 || !str.equals("vivo")) {
                                        return false;
                                    }
                                    return ((Boolean) C0MCK.LJFF.getValue()).booleanValue();
                                }
                                if (!str.equals("oppo")) {
                                    return false;
                                }
                                return ((Boolean) C0MCK.LJ.getValue()).booleanValue();
                            }
                            if (!str.equals("all")) {
                                return false;
                            }
                            return true;
                        }
                        if (!str.equals("mi")) {
                            return false;
                        }
                        Lazy lazy = C0MCK.LIZ;
                        if (!((Boolean) C0MCK.LIZ.getValue()).booleanValue()) {
                            return false;
                        }
                        if (list != null && !list.isEmpty() && !list.contains(C0MCK.LIZIZ.getValue())) {
                            return false;
                        }
                        return true;
                    }
                    if (!str.equals("hw")) {
                        return false;
                    }
                    Lazy lazy2 = C0MCK.LIZ;
                    if (!((Boolean) C0MCK.LIZJ.getValue()).booleanValue()) {
                        return false;
                    }
                    if (list != null && !list.isEmpty() && !list.contains(C0MCK.LIZLLL.getValue())) {
                        return false;
                    }
                    return true;
                }

                public final Cursor LIZIZ(Uri uri, String[] strArr) {
                    boolean z;
                    boolean z2;
                    C319680CYh next;
                    boolean z3;
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    ContentResolver contentResolver22 = this.LIZ;
                    String strRemovePrefix = null;
                    try {
                        C358201Kn c358201Kn = (C358201Kn) C352001Id.LIZ.getValue();
                        if (c358201Kn == null || !c358201Kn.LIZ()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            List<C319680CYh> listLIZIZ = c358201Kn.LIZIZ();
                            if (listLIZIZ == null || listLIZIZ.isEmpty()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                Iterator<C319680CYh> it = c358201Kn.LIZIZ().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (next.LIZJ() && LIZ(next.LIZ(), next.LJ())) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                if (next != null) {
                                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                                    List<String> listLIZIZ2 = next.LIZIZ();
                                    if (listLIZIZ2 != null) {
                                        linkedHashSet.addAll(listLIZIZ2);
                                    }
                                    List<String> listLIZLLL = next.LIZLLL();
                                    if (listLIZLLL != null) {
                                        linkedHashSet.addAll(listLIZLLL);
                                    }
                                    if (!linkedHashSet.isEmpty()) {
                                        String strC = "";
                                        Iterator it2 = linkedHashSet.iterator();
                                        while (it2.hasNext()) {
                                            String str = (String) it2.next();
                                            if (str.length() <= 0) {
                                                z3 = false;
                                            } else {
                                                z3 = true;
                                            }
                                            if (z3) {
                                                new StringBuilder();
                                                strC = O.C(strC, " AND _data not like '%", str, "%'");
                                            }
                                        }
                                        strRemovePrefix = StringsKt__StringsKt.removePrefix(strC, (CharSequence) " AND ");
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro15.con116", "mod3sel3", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        CrashlyticsWrapper.logException(th);
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver22, uri, strArr, strRemovePrefix, null, null);
                }
            }.LIZIZ(data, C0M8I.LIZ);
            if (cursorLIZIZ2 != null && cursorLIZIZ2.moveToFirst()) {
                MediaModel mediaModel2 = new MediaModel(cursorLIZIZ2.getLong(0));
                mediaModel2.setType(1);
                mediaModel2.setFilePath(cursorLIZIZ2.getString(1));
                mediaModel2.setDate(cursorLIZIZ2.getLong(2));
                mediaModel2.setDateModify(cursorLIZIZ2.getLong(3));
                mediaModel2.setWidth(cursorLIZIZ2.getInt(4));
                mediaModel2.setHeight(cursorLIZIZ2.getInt(5));
                mediaModel2.setMimeType(cursorLIZIZ2.getString(6));
                mediaModel2.setDuration(cursorLIZIZ2.getLong(7));
                mediaModel2.setFileSize(cursorLIZIZ2.getLong(8));
                mediaModel2.setThumbnail(cursorLIZIZ2.getString(9));
                C0M88 c0m882 = this.d;
                if (c0m882 != null && (mutableLiveData = c0m882.j) != null) {
                    mutableLiveData.postValue(mediaModel2);
                }
                C1745020vOz.LJIIIIZZ(getContext(), "你已选择一条视频", 0, 12);
                ((TextView) _$_findCachedViewById(R.id._4jb_res_0x7f0ac622)).setHint("你已选择一条视频");
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
