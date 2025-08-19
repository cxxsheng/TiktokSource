package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPlacerRevisitVideoExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.ClickGuidePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.QuestionnairePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.dislike.DislikePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.gesture.GesturePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route.RouteInnerPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.utils.CardType;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0tv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1687990tv0 extends C2Card implements InterfaceC1687100ttZ, InterfaceC1688340tvZ, InterfaceC1686980ttN {
    public final /* synthetic */ C1687120ttb n = new C1687120ttb();
    public final /* synthetic */ C1688140tvF o = new C1688140tvF();
    public final /* synthetic */ C1687310ttu p = new C1687310ttu();
    public final String q = CardType.STATIC_COPY_RIGHT_VIDEO.getType();

    @Override // X.InterfaceC1688340tvZ
    public final String LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.o.LIZ(aweme);
    }

    @Override // X.InterfaceC1687100ttZ
    public final Map<String, Object> LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.n.LIZIZ(aweme);
    }

    @Override // X.InterfaceC1687100ttZ
    public boolean LJ() {
        this.n.getClass();
        return false;
    }

    @Override // X.InterfaceC1688340tvZ
    public final boolean LJFF() {
        this.o.getClass();
        return true;
    }

    @Override // X.InterfaceC1687100ttZ
    public final AbstractC2204171B8i LJI() {
        this.n.getClass();
        return null;
    }

    @Override // X.InterfaceC1687100ttZ
    public final C2226908hE LJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.n.LJII(aweme);
    }

    @Override // X.InterfaceC1686980ttN
    public final String LJIIIIZZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.p.LJIIIIZZ(aweme);
    }

    @Override // X.InterfaceC1687100ttZ
    public final void LJIIJ() {
        this.n.getClass();
    }

    @Override // X.InterfaceC1686980ttN
    public final boolean LJIIJJI() {
        return this.p.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final float LJJIJIL() {
        return 0.49f;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final float LJJIJLIJ() {
        return 0.51f;
    }

    @Override // X.InterfaceC1686980ttN
    public final int getTextColor() {
        return this.p.getTextColor();
    }

    @Override // X.InterfaceC1686980ttN
    public final float getTextSize() {
        return this.p.getTextSize();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final String LJJIJIIJIL() {
        return this.q;
    }

    @Override // X.InterfaceC1688340tvZ
    public final Float LJIIIZ() {
        this.o.getClass();
        return C1688210tvM.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        List<AbstractC2204171B8i> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new GesturePresenter(), new RouteInnerPresenter(), new C1688260tvR(), new DislikePresenter(), new QuestionnairePresenter(), new C1688380tvd(this), new ClickGuidePresenter(), new C0MZY(), new C2203191B4o());
        C1685680trH.LIZ(new C1686690tsu(), listMutableListOf, MLChannelPlacerRevisitVideoExp.LIZ());
        return listMutableListOf;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<C2Section> LJIILL() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new C2Section[]{new C1687090ttY(this), new C1687400tu3(new C2021707pE(18.0f)), new C2Section() { // from class: X.0tr1
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC2204171B8i() { // from class: X.0977
                    @Override // X.AbstractC2204171B8i
                    public final void onBindData(Aweme aweme) {
                        TextView textView;
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        View rootView = getRootView();
                        if ((rootView instanceof AppCompatTextView) && (textView = (TextView) rootView) != null) {
                            AnonymousClass0976.LIZIZ(aweme, textView);
                        }
                    }
                });
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                appCompatTextView.setId(R.id.c6a);
                SceneContextHookUtil.setViewInvokePoint(appCompatTextView, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.episode.EpisodeUpdateSection.generateSectionView()");
                appCompatTextView.setTextSize(11.0f);
                appCompatTextView.setTextColor(ViewExtentionKt.getResToColor(R.color.ConstTextInverse));
                appCompatTextView.setShadowLayer(2.0f, 0.0f, 0.0f, ViewExtentionKt.getResToColor(R.color.__res_0x7f0613f3));
                c1688390tve.getClass();
                return C1688390tve.LIZ(appCompatTextView);
            }
        }, new C1688040tv5(this), new C2Section() { // from class: X.0tqz
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC2204171B8i() { // from class: X.092K
                    @Override // X.AbstractC2204171B8i
                    public final void onBindData(Aweme aweme) {
                        TextView textView;
                        LVideoBriefStruct lVideoBriefStruct;
                        int iIntValue;
                        String strLIZ;
                        String strValueOf;
                        String str;
                        List<String> list;
                        List listTake;
                        List<String> list2;
                        Object objFirstOrNull;
                        List<Integer> list3;
                        Integer num;
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        View rootView = getRootView();
                        if (!(rootView instanceof AppCompatTextView) || (textView = (TextView) rootView) == null || (lVideoBriefStruct = aweme.lvideoBrief) == null) {
                            return;
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
                        int i = 0;
                        if (albumInfoStruct != null && (list3 = albumInfoStruct.typeList) != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0600f2);
                        ArrayList arrayList2 = new ArrayList();
                        AlbumInfoStruct albumInfoStruct2 = lVideoBriefStruct.albumInfo;
                        if (albumInfoStruct2 == null || (strLIZ = albumInfoStruct2.albumType) == null) {
                            strLIZ = C09EQ.LIZ(iIntValue);
                        }
                        if (strLIZ != null && strLIZ.length() != 0) {
                            arrayList2.add(strLIZ);
                        }
                        AlbumInfoStruct albumInfoStruct3 = lVideoBriefStruct.albumInfo;
                        if (albumInfoStruct3 != null && (list2 = albumInfoStruct3.categoryStrType) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) != null) {
                            arrayList2.add(objFirstOrNull);
                        }
                        AlbumInfoStruct albumInfoStruct4 = lVideoBriefStruct.albumInfo;
                        if (albumInfoStruct4 != null && (list = albumInfoStruct4.categoryStrTopic) != null && (listTake = CollectionsKt___CollectionsKt.take(list, Math.min(2, list.size()))) != null) {
                            arrayList2.addAll(listTake);
                        }
                        AlbumInfoStruct albumInfoStruct5 = lVideoBriefStruct.albumInfo;
                        if (albumInfoStruct5 != null && (str = albumInfoStruct5.region) != null) {
                            arrayList2.add(str);
                        }
                        List listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList2);
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listDistinct) {
                            if (!StringsKt__StringsKt.isBlank((String) obj)) {
                                arrayList3.add(obj);
                            }
                        }
                        boolean zIsEmpty = arrayList3.isEmpty();
                        Collection collectionListOf = arrayList3;
                        if (zIsEmpty) {
                            AlbumInfoStruct albumInfoStruct6 = lVideoBriefStruct.albumInfo;
                            String str2 = "";
                            if (albumInfoStruct6 != null) {
                                long j = albumInfoStruct6.releaseTime;
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(j * 1000);
                                if (calendar.getTimeInMillis() <= 0) {
                                    strValueOf = "";
                                } else {
                                    strValueOf = String.valueOf(calendar.get(1));
                                    if (strValueOf != null) {
                                    }
                                }
                                str2 = strValueOf;
                            }
                            collectionListOf = CollectionsKt__CollectionsJVMKt.listOf(str2);
                        }
                        for (Object obj2 : collectionListOf) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            String str3 = (String) obj2;
                            if (i <= 2) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) "丨");
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                }
                                spannableStringBuilder.append((CharSequence) str3);
                            }
                            i = i2;
                        }
                        textView.setText(spannableStringBuilder);
                    }
                });
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                appCompatTextView.setId(R.id.c58);
                SceneContextHookUtil.setViewInvokePoint(appCompatTextView, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.albuminfo.AlbumTypeSection.generateSectionView()");
                appCompatTextView.setTextSize(11.0f);
                appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                appCompatTextView.setMaxLines(1);
                appCompatTextView.setTextColor(ViewExtentionKt.getResToColor(R.color.__res_0x7f060198));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView, new ViewGroup.MarginLayoutParams(-1, -2));
                c1688390tve.getClass();
                return C1688390tve.LIZ(appCompatTextView);
            }
        }, new C1687910tus(), new C1686500tsb(), new C1686960ttL(this)}));
        C1685680trH.LIZ(new C1688070tv8(), arrayList, LocalTest.get().isMLChannelDebugOpen());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final Map<KClass<? extends C2Section>, Integer> LJIILJJIL() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(MapsKt__MapsKt.mapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687090ttY.class), Integer.valueOf(R.id.e5__res_0x7f0a257a)), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1686500tsb.class), Integer.valueOf(R.id.fck)), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687400tu3.class), Integer.valueOf(R.id.wxm)), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687910tus.class), Integer.valueOf(R.id.xm9)), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1688040tv5.class), Integer.valueOf(R.id._0oc_res_0x7f0aada8)), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1685500tqz.class), Integer.valueOf(R.id.ahk)), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1685520tr1.class), Integer.valueOf(R.id._3vw_res_0x7f0ac1d0))));
        return linkedHashMap;
    }

    @Override // X.InterfaceC1687100ttZ
    public final Pair<Integer, Integer> LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.n.getClass();
        return AnonymousClass0976.LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final boolean LJJIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C1688430tvi.LIZLLL(aweme);
    }

    @Override // X.InterfaceC1688340tvZ
    public final void LIZLLL(Aweme aweme, TextView textView) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.o.getClass();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    /* renamed from: LJJJ, reason: merged with bridge method [inline-methods] */
    public InterfaceC1688460tvl LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d2609);
    }
}
