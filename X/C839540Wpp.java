package X;

import Y.ACListenerS57S0100000_20;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0Wpp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839540Wpp extends AbstractC843410Ww4 {

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<Float> f2393m;
    public final List<DuxSelectionPanelView.SelectionItemData> n;
    public DuxBasicPanel o;

    public C839540Wpp() {
        ArrayList<Float> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.75f), Float.valueOf(1.0f), Float.valueOf(1.25f), Float.valueOf(1.5f), Float.valueOf(2.0f));
        this.f2393m = arrayListArrayListOf;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListArrayListOf, 10));
        Iterator<Float> it = arrayListArrayListOf.iterator();
        while (it.hasNext()) {
            float fFloatValue = it.next().floatValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fFloatValue);
            sb.append((char) 20493);
            String strRelease = StringBuilderCache.release(sb);
            if (fFloatValue == 1.0f) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("（正常）");
                strRelease = StringBuilderCache.release(sb2);
            }
            arrayList.add(new DuxSelectionPanelView.SelectionItemData(null, strRelease, null, 13));
        }
        this.n = arrayList;
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.a7u);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS57S0100000_20(this, 3));
        }
    }
}
