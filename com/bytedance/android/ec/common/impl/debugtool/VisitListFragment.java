package com.bytedance.android.ec.common.impl.debugtool;

import X.C0B57;
import X.C286470B4o;
import X.C286480B4p;
import X.C286490B4q;
import X.C286500B4r;
import X.C286570B4y;
import Y.ACListenerS43S0100000_6;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.uikit.base.ImmersiveAppCompatDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class VisitListFragment extends AppCompatDialogFragment implements SceneInterface {
    public static final C286500B4r Companion = new Object() { // from class: X.0B4r
    };
    public String keyName;
    public boolean waitingCopy;
    public DebugMode debugMode = DebugMode.NORMAL;
    public final Lazy theAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 6));
    public final Lazy theLayoutManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 7));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/ec/common/impl/debugtool/VisitListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VisitListFragment";
    }

    private final LinearLayoutManager getTheLayoutManager() {
        return (LinearLayoutManager) this.theLayoutManager$delegate.getValue();
    }

    public final C286570B4y getTheAdapter() {
        return (C286570B4y) this.theAdapter$delegate.getValue();
    }

    private final void setupRVView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        RecyclerView recyclerView;
        View view = getView();
        if (view != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wrh)) != null) {
            recyclerView.setLayoutManager(getTheLayoutManager());
            recyclerView.setAdapter(getTheAdapter());
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v80)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS43S0100000_6(this, 15));
        }
        View view3 = getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.v82)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS43S0100000_6(this, 16));
        }
        View view4 = getView();
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.v81)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 17));
        }
    }

    public final void enterComparePage() {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        List<C286490B4q> list = getTheAdapter().b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C286490B4q) obj).LIZLLL) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() != 2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(getContext(), "只能选择2个才能比较", 1));
            return;
        }
        Activity activityLIZ = C0B57.LIZ(getContext());
        if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            C286470B4o c286470B4o = VisitDetailFragment.Companion;
            JSONObject jSONObjectGenerateCompareJson = generateCompareJson(((C286490B4q) arrayList.get(0)).LIZJ, ((C286490B4q) arrayList.get(1)).LIZJ, "");
            c286470B4o.getClass();
            C286470B4o.LIZ(supportFragmentManager, jSONObjectGenerateCompareJson);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("record_key");
        } else {
            string = null;
        }
        this.keyName = string;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        if (context != null) {
            return new ImmersiveAppCompatDialog(context, R.style.__res_0x7f120459);
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setupRVView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d346d, viewGroup);
    }

    private final JSONObject generateCompareJson(JSONObject jSONObject, JSONObject jSONObject2, String str) throws JSONException {
        List arrayList;
        List arrayList2;
        Object objOpt;
        Object objOpt2;
        Object objOpt3;
        Iterator<String> itKeys;
        Sequence sequenceAsSequence;
        Iterator<String> itKeys2;
        Sequence sequenceAsSequence2;
        if (jSONObject == null || (itKeys2 = jSONObject.keys()) == null || (sequenceAsSequence2 = SequencesKt__SequencesKt.asSequence(itKeys2)) == null || (arrayList = SequencesKt___SequencesKt.toList(sequenceAsSequence2)) == null) {
            arrayList = new ArrayList();
        }
        if (jSONObject2 == null || (itKeys = jSONObject2.keys()) == null || (sequenceAsSequence = SequencesKt__SequencesKt.asSequence(itKeys)) == null || (arrayList2 = SequencesKt___SequencesKt.toList(sequenceAsSequence)) == null) {
            arrayList2 = new ArrayList();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (arrayList2.contains(obj)) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!arrayList2.contains(obj2)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (!arrayList.contains(obj3)) {
                arrayList5.add(obj3);
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        Iterator it = arrayList3.iterator();
        while (true) {
            Object objOpt4 = null;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            if (jSONObject != null) {
                objOpt3 = jSONObject.opt(str2);
            } else {
                objOpt3 = null;
            }
            if (jSONObject2 != null) {
                objOpt4 = jSONObject2.opt(str2);
            }
            if ((objOpt3 instanceof String) && (objOpt4 instanceof String)) {
                String str3 = (String) objOpt3;
                JSONObject jSONObjectLIZ = C286480B4p.LIZ(str3);
                String str4 = (String) objOpt4;
                JSONObject jSONObjectLIZ2 = C286480B4p.LIZ(str4);
                if (jSONObjectLIZ != null && jSONObjectLIZ2 != null) {
                    jSONObject3.put(strRelease, generateCompareJson(jSONObjectLIZ, jSONObjectLIZ2, ""));
                } else if (Intrinsics.areEqual(objOpt3, objOpt4)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("☑️ ");
                    sb2.append(str3);
                    jSONObject3.put(strRelease, StringBuilderCache.release(sb2));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("❌ ");
                    sb3.append(str3);
                    sb3.append(" <-> ");
                    sb3.append(str4);
                    jSONObject3.put(strRelease, StringBuilderCache.release(sb3));
                }
            } else if ((objOpt3 instanceof JSONObject) && (objOpt4 instanceof JSONObject)) {
                jSONObject3.put(strRelease, generateCompareJson((JSONObject) objOpt3, (JSONObject) objOpt4, ""));
            } else if (Intrinsics.areEqual(objOpt3, objOpt4)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("☑️ ");
                sb4.append(objOpt3);
                jSONObject3.put(strRelease, StringBuilderCache.release(sb4));
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("👻 ");
                sb5.append(objOpt3);
                sb5.append(" <-> ");
                sb5.append(objOpt4);
                jSONObject3.put(strRelease, StringBuilderCache.release(sb5));
            }
        }
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            String str5 = (String) it2.next();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("1⃣️");
            sb6.append(str5);
            String strRelease2 = StringBuilderCache.release(sb6);
            if (jSONObject != null) {
                objOpt2 = jSONObject.opt(str5);
            } else {
                objOpt2 = null;
            }
            if (objOpt2 instanceof JSONObject) {
                jSONObject3.put(strRelease2, generateCompareJson((JSONObject) objOpt2, null, "1⃣️"));
            } else if (objOpt2 instanceof String) {
                JSONObject jSONObjectLIZ3 = C286480B4p.LIZ((String) objOpt2);
                if (jSONObjectLIZ3 != null) {
                    jSONObject3.put(strRelease2, generateCompareJson(jSONObjectLIZ3, null, "1⃣️"));
                } else {
                    jSONObject3.put(strRelease2, objOpt2);
                }
            } else {
                jSONObject3.put(strRelease2, objOpt2);
            }
        }
        Iterator it3 = arrayList5.iterator();
        while (it3.hasNext()) {
            String str6 = (String) it3.next();
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("2⃣️");
            sb7.append(str6);
            String strRelease3 = StringBuilderCache.release(sb7);
            if (jSONObject2 != null) {
                objOpt = jSONObject2.opt(str6);
            } else {
                objOpt = null;
            }
            if (objOpt instanceof JSONObject) {
                jSONObject3.put(strRelease3, generateCompareJson(null, (JSONObject) objOpt, "2⃣️"));
            } else if (objOpt instanceof String) {
                JSONObject jSONObjectLIZ4 = C286480B4p.LIZ((String) objOpt);
                if (jSONObjectLIZ4 != null) {
                    jSONObject3.put(strRelease3, generateCompareJson(null, jSONObjectLIZ4, "2⃣️"));
                } else {
                    jSONObject3.put(strRelease3, objOpt);
                }
            } else {
                jSONObject3.put(strRelease3, objOpt);
            }
        }
        return jSONObject3;
    }
}
