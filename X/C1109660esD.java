package X;

import android.view.ViewStub;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.NLETimeLine;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0esD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109660esD {
    public final ViewStub LIZ;
    public Function0<? extends INLEMediaSession> LIZIZ;
    public Function0<? extends NLEModel> LIZJ;
    public NLETimeLine LIZLLL;
    public ConstraintLayout LJ;
    public RecyclerView LJFF;
    public ConstraintLayout LJI;
    public final ArrayList<C782930Ugi> LJII;
    public TextView LJIIIIZZ;
    public Button LJIIIZ;

    public C1109660esD(ViewStub rootStub) {
        Intrinsics.checkNotNullParameter(rootStub, "rootStub");
        this.LIZ = rootStub;
        this.LJII = new ArrayList<>();
    }

    public final void LIZIZ(JSONObject jSONObject) throws JSONException {
        RecyclerView.Adapter adapter;
        NLETimeLine nLETimeLine = this.LIZLLL;
        if (nLETimeLine != null) {
            nLETimeLine.setCanHandleTouchEv(false);
        }
        ConstraintLayout constraintLayout = this.LJI;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        this.LJII.clear();
        LIZ(jSONObject, 0, this.LJII);
        RecyclerView recyclerView = this.LJFF;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
    }

    public static void LIZ(JSONObject jSONObject, int i, ArrayList arrayList) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNull(itKeys);
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof JSONObject) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(next);
                sb.append(": {");
                arrayList.add(new C782930Ugi(i, StringBuilderCache.release(sb)));
                LIZ((JSONObject) objOpt, i + 1, arrayList);
                arrayList.add(new C782930Ugi(i, "}"));
            } else if (objOpt instanceof JSONArray) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(next);
                sb2.append(": [");
                arrayList.add(new C782930Ugi(i, StringBuilderCache.release(sb2)));
                JSONArray jSONArray = (JSONArray) objOpt;
                int i2 = i + 1;
                int length = jSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    Object obj = jSONArray.get(i3);
                    if (obj instanceof JSONObject) {
                        arrayList.add(new C782930Ugi(i2, "{"));
                        LIZ((JSONObject) obj, i2 + 1, arrayList);
                        arrayList.add(new C782930Ugi(i2, "}"));
                    }
                }
                arrayList.add(new C782930Ugi(i, "]"));
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(next);
                sb3.append(": ");
                sb3.append(objOpt);
                sb3.append(' ');
                arrayList.add(new C782930Ugi(i, StringBuilderCache.release(sb3)));
            }
        }
    }
}
