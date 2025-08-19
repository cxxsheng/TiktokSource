package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeOption;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeOptionItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15K6, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15K6 {
    public final LinearLayout LIZ;
    public final boolean LIZIZ;
    public final Function0<Unit> LIZJ;
    public boolean LIZLLL;
    public final List<C15K8> LJ;
    public final C15K7 LJFF;

    public final void LIZJ() {
        this.LIZ.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZ);
        ((ArrayList) this.LJ).clear();
    }

    public final boolean LIZIZ() {
        if (!((ArrayList) this.LJ).isEmpty()) {
            List<C15K8> list = this.LJ;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    if (((C15K8) it.next()).LIZ.isChecked()) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final List<String> LIZLLL() {
        String strLIZIZ;
        List<C15K8> list = this.LJ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C15K8) next).LIZ.isChecked()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            SkyEyeOptionItem skyEyeOptionItem = ((C15K8) it2.next()).LIZIZ;
            if (skyEyeOptionItem == null || (strLIZIZ = skyEyeOptionItem.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            arrayList2.add(strLIZIZ);
        }
        return CollectionsKt___CollectionsKt.toList(arrayList2);
    }

    public final void LIZ(SkyEyeOption option) throws Throwable {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer numLIZIZ;
        Intrinsics.checkNotNullParameter(option, "option");
        LIZJ();
        this.LIZ.setVisibility(0);
        if (option.LIZIZ() == null || ((numLIZIZ = option.LIZIZ()) != null && numLIZIZ.intValue() == 0)) {
            z = true;
        } else {
            z = false;
        }
        this.LIZLLL = z;
        List<SkyEyeOptionItem> listLIZ = option.LIZ();
        if (listLIZ != null) {
            for (SkyEyeOptionItem skyEyeOptionItem : listLIZ) {
                if (skyEyeOptionItem != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ.getContext()), R.layout.__res_0x7f0d1c6e, this.LIZ, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.CheckBox");
                    CheckBox checkBox = (CheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    if (this.LIZIZ) {
                        ViewGroup.LayoutParams layoutParams = checkBox.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            Context context = this.LIZ.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            marginLayoutParams.topMargin = DimensUtilKt.dp2Px(context, 6.0f);
                            Context context2 = this.LIZ.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            marginLayoutParams.bottomMargin = DimensUtilKt.dp2Px(context2, 6.0f);
                        }
                    }
                    C15K8 c15k8 = new C15K8(checkBox);
                    ((ArrayList) this.LJ).add(c15k8);
                    C15K7 listener = this.LJFF;
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    c15k8.LIZIZ = skyEyeOptionItem;
                    c15k8.LIZ.setChecked(Intrinsics.areEqual(skyEyeOptionItem.LIZ(), Boolean.TRUE));
                    CheckBox checkBox2 = c15k8.LIZ;
                    String strLIZJ = skyEyeOptionItem.LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    checkBox2.setText(strLIZJ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(c15k8.LIZ, listener);
                    this.LIZ.addView(checkBox);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.15K7] */
    public C15K6(LinearLayout container, boolean z, Function0<Unit> refreshButtonCallback) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(refreshButtonCallback, "refreshButtonCallback");
        this.LIZ = container;
        this.LIZIZ = z;
        this.LIZJ = refreshButtonCallback;
        this.LJ = new ArrayList();
        this.LJFF = new CompoundButton.OnCheckedChangeListener() { // from class: X.15K7
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                if (z2) {
                    C15K6 c15k6 = this.a;
                    if (!c15k6.LIZLLL) {
                        List<C15K8> list = c15k6.LJ;
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((ArrayList) list).iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            C15K8 c15k8 = (C15K8) next;
                            if (c15k8.LIZ.isChecked() && !Intrinsics.areEqual(c15k8.LIZ, compoundButton)) {
                                arrayList.add(next);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ((C15K8) it2.next()).LIZ.setChecked(false);
                            arrayList2.add(Unit.INSTANCE);
                        }
                    }
                }
                this.a.LIZJ.invoke();
            }
        };
    }
}
