package X;

import Y.AConsumerS121S0100000_34;
import Y.AFunctionS466S0100000_34;
import Y.AOSubscribeS362S0200000_12;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.KeyModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemTipsContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS62S1300000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745660vQ1 extends AbstractC1745650vQ0<PlogItemTipsContent> {
    public int LJFF;
    public DmtTextView LJI;

    @Override // X.AbstractC1745650vQ0
    public final void LJ(C1745670vQ2 plogCellData) {
        Intrinsics.checkNotNullParameter(plogCellData, "plogCellData");
    }

    @Override // X.AbstractC1745650vQ0
    public final View LIZIZ() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d19eb, null, false);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0lz_res_0x7f0aad47);
        this.LJI = dmtTextView;
        this.LIZLLL = dmtTextView;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1745660vQ1(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static SpannableString LJI(int i) {
        SpannableString spannableString = new SpannableString(ProfileManager.VERSION);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C1101704Cm(C0FDZ.LIZ(i)), 0, 1, 17);
        return spannableString;
    }

    public final void LJFF(PlogItemTipsContent data, C1745670vQ2 plogCellData) {
        ViewGroup.LayoutParams layoutParams;
        ArrayList arrayList;
        String text;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(plogCellData, "plogCellData");
        LIZ(data, plogCellData);
        DmtTextView dmtTextView = this.LJI;
        if (dmtTextView != null) {
            layoutParams = dmtTextView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = this.LJFF;
            }
        } else {
            layoutParams = null;
        }
        DmtTextView dmtTextView2 = this.LJI;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, layoutParams);
        }
        if (Intrinsics.areEqual(this.LIZIZ, data)) {
            return;
        }
        this.LIZIZ = data;
        List<KeyModel> keys = data.getKeys();
        if (keys != null) {
            arrayList = new ArrayList();
            for (Object obj : keys) {
                if (C1748690vUu.LIZ(((KeyModel) obj).getKey())) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        PlogItemTipsContent plogItemTipsContent = (PlogItemTipsContent) this.LIZIZ;
        if (plogItemTipsContent == null || (text = plogItemTipsContent.getText()) == null) {
            text = "";
        }
        LJII(text, arrayList, null);
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                KeyModel keyModel = (KeyModel) next;
                Integer type = keyModel.getType();
                if (type != null && type.intValue() == 1) {
                    Map<String, String> ext = keyModel.getExt();
                    if (ext != null) {
                        str = ext.get("avatarUrl");
                    } else {
                        str = null;
                    }
                    if (C1748690vUu.LIZ(str)) {
                        arrayList2.add(next);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                final HashMap map = new HashMap();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Observable observableCreate = Observable.create(new AOSubscribeS362S0200000_12(this.LIZ, (KeyModel) it2.next(), 5));
                    Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                    arrayList3.add(observableCreate);
                }
                Observable.zip(arrayList3, new AFunctionS466S0100000_34(new Function1<Object[], Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.plogcell.TextTipsPlogBlock$loadWithImageText$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr) {
                        Pair pair;
                        Object[] ret = objArr;
                        Intrinsics.checkNotNullParameter(ret, "ret");
                        HashMap<KeyModel, Bitmap> map2 = map;
                        for (Object obj2 : ret) {
                            if ((obj2 instanceof Pair) && (pair = (Pair) obj2) != null) {
                                map2.put(pair.getFirst(), pair.getSecond());
                            } else {
                                IMLog2.LIZJ(IMModuleTag.FORMAT_PLOG, "ret forEach is Null");
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, 9)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS62S1300000_34(map, (HashMap<KeyModel, Bitmap>) this, (C1745660vQ1) text, (String) arrayList, (List<KeyModel>) 8), 54), new AConsumerS121S0100000_34(AFLambdaS365S0000000_12.get$arr$(343), 54));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(java.lang.String r19, java.util.List r20, java.util.HashMap r21) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1745660vQ1.LJII(java.lang.String, java.util.List, java.util.HashMap):void");
    }
}
