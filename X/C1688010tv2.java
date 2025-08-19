package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c1card.C1CardMonitorPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route.RouteInnerPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.PlayerContainerSection;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.StaticContainerSection;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.history.HistoryPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.normal.NormalContainerSection;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.utils.CardType;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0tv2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1688010tv2 extends C2Card implements C0MES, InterfaceC2204151B8g {
    public final C1688200tvL n = new C1688130tvE() { // from class: X.0tvL
        @Override // X.C1688130tvE, X.InterfaceC1688340tvZ
        public final String LIZ(Aweme aweme) {
            AlbumInfoStruct albumInfoStruct;
            AlbumInfoStruct albumInfoStruct2;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && albumInfoStruct.title != null) {
                if (lVideoBriefStruct == null || (albumInfoStruct2 = lVideoBriefStruct.albumInfo) == null) {
                    return null;
                }
                return albumInfoStruct2.title;
            }
            return aweme.getDesc();
        }
    };
    public final C1688190tvK o = new InterfaceC1688340tvZ() { // from class: X.0tvK
        @Override // X.InterfaceC1688340tvZ
        public final boolean LJFF() {
            return true;
        }

        @Override // X.InterfaceC1688340tvZ
        public final Float LJIIIZ() {
            return null;
        }

        @Override // X.InterfaceC1688340tvZ
        public final String LIZ(Aweme aweme) {
            AlbumInfoStruct albumInfoStruct;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                return albumInfoStruct.subTitle;
            }
            return null;
        }

        @Override // X.InterfaceC1688340tvZ
        public final void LIZLLL(Aweme aweme, TextView textView) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
        }
    };
    public final C1687300ttt p = new C1687300ttt(new C1687330ttw(false, false, 14), false, 12);
    public final C092J q = new C1687740tub() { // from class: X.092J
        @Override // X.C1687740tub, X.InterfaceC1687770tue
        public final void LIZIZ(Aweme aweme, TextView textView) {
            int iIntValue;
            String strLIZ;
            boolean z;
            String str;
            List<String> list;
            String str2;
            List<String> list2;
            String str3;
            List<Integer> list3;
            Integer num;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(textView, "textView");
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct == null) {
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
            AlbumInfoStruct albumInfoStruct2 = lVideoBriefStruct.albumInfo;
            if (albumInfoStruct2 == null || (strLIZ = albumInfoStruct2.albumType) == null) {
                strLIZ = C09EQ.LIZ(iIntValue);
            }
            if (strLIZ != null && strLIZ.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append('|');
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
            }
            AlbumInfoStruct albumInfoStruct3 = lVideoBriefStruct.albumInfo;
            if (albumInfoStruct3 != null && (list2 = albumInfoStruct3.categoryStrType) != null && (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str3);
                sb2.append('|');
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
            }
            AlbumInfoStruct albumInfoStruct4 = lVideoBriefStruct.albumInfo;
            if (albumInfoStruct4 != null && (list = albumInfoStruct4.categoryStrTopic) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str2);
                sb3.append('|');
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb3));
            }
            AlbumInfoStruct albumInfoStruct5 = lVideoBriefStruct.albumInfo;
            if (albumInfoStruct5 != null && (str = albumInfoStruct5.region) != null) {
                spannableStringBuilder.append((CharSequence) str);
            }
            Drawable drawable = ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f0848d6);
            if (drawable != null) {
                drawable.setBounds(0, (int) UtilityKotlinExtentionsKt.getDp(1), (int) UtilityKotlinExtentionsKt.getDp(1), (int) UtilityKotlinExtentionsKt.getDp(10));
                int i2 = 0;
                while (i < spannableStringBuilder.length()) {
                    int i3 = i2 + 1;
                    if (spannableStringBuilder.charAt(i) == '|') {
                        try {
                            spannableStringBuilder.setSpan(new C2186408ah(drawable), i2, i3, 33);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.car.c1.cop3.pla72", "binicna", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    i++;
                    i2 = i3;
                }
            }
            textView.setText(spannableStringBuilder);
        }
    };
    public final C1687320ttv r = new C1687320ttv(new C1687330ttw(false, false, 14), new C1687360ttz(false, 2));

    @Override // X.InterfaceC2204151B8g
    public final View LJIJJLI() {
        return null;
    }

    @Override // X.InterfaceC2204151B8g
    public final boolean LJJIII() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final String LJJIJIIJIL() {
        return CardType.PLAYABLE_COPY_RIGHT_VIDEO.getType();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2204171B8i[]{new RouteInnerPresenter(), new C1688380tvd(this.n), new HistoryPresenter(), new C1CardMonitorPresenter()});
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final Map<KClass<? extends C2Section>, Integer> LJIILJJIL() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PlayerContainerSection.class);
        Integer numValueOf = Integer.valueOf(R.id.v4__res_0x7f0a90bb);
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(C1686820tt7.class);
        Integer numValueOf2 = Integer.valueOf(R.id.l3__res_0x7f0a5191);
        return MapsKt__MapsKt.mapOf(TuplesKt.to(orCreateKotlinClass, numValueOf), TuplesKt.to(Reflection.getOrCreateKotlinClass(StaticContainerSection.class), numValueOf), TuplesKt.to(Reflection.getOrCreateKotlinClass(NormalContainerSection.class), numValueOf), TuplesKt.to(orCreateKotlinClass2, numValueOf2), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687340ttx.class), numValueOf2), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687930tuu.class), Integer.valueOf(R.id.vhs)));
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<C2Section> LJIILL() {
        List<C2Section> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new PlayerContainerSection(), new StaticContainerSection(), new NormalContainerSection(), new C1688100tvB(R.id.tv_title, this.n), new C1688100tvB(R.id.yb6, this.o), new C1687750tuc(this.q), new C1687930tuu());
        if (this.p.LIZ) {
            listMutableListOf.add(new C1686820tt7());
        }
        C1687330ttw c1687330ttw = this.p.LIZIZ;
        if (c1687330ttw.LIZ) {
            listMutableListOf.add(new C1687340ttx(c1687330ttw));
        }
        if (LocalTest.get().isMLChannelDebugOpen()) {
            listMutableListOf.add(new C1688070tv8());
        }
        return listMutableListOf;
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZIII(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final boolean LJJIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C1688430tvi.LIZJ(aweme) && aweme.lvideoBrief != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    /* renamed from: LJJJ, reason: merged with bridge method [inline-methods] */
    public InterfaceC1688460tvl LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        LJIJ().LJIIJ(this.p, "DescConfig");
        LJIJ().LJIIJ(this.r, "NormalContainer");
        LJIJ().LJIIJ(new C1687000ttP() { // from class: X.0tv9
            @Override // X.C1687000ttP, X.InterfaceC1686980ttN
            public final boolean LJIIJJI() {
                return true;
            }

            @Override // X.C1687000ttP, X.InterfaceC1686980ttN
            public final int getTextColor() {
                return R.color.ConstTextInverse;
            }

            @Override // X.C1687000ttP, X.InterfaceC1686980ttN
            public final String LJIIIIZZ(Aweme aweme) {
                int iIntValue;
                int i;
                Integer numValueOf;
                String str;
                long j;
                List<Integer> list;
                Integer num;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
                if (lVideoBriefStruct == null) {
                    return "";
                }
                AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
                if (albumInfoStruct != null && (list = albumInfoStruct.typeList) != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iIntValue == 1) {
                    EpisodeInfoStructNew episodeInfoStructNew = lVideoBriefStruct.episodeInfo;
                    if (episodeInfoStructNew != null) {
                        j = episodeInfoStructNew.duration;
                    } else {
                        j = 0;
                    }
                    return AnonymousClass0976.LIZJ((int) (j * 1000));
                }
                AlbumInfoStruct albumInfoStruct2 = lVideoBriefStruct.albumInfo;
                if (albumInfoStruct2 != null) {
                    i = albumInfoStruct2.seqsCount;
                    numValueOf = Integer.valueOf(albumInfoStruct2.status);
                } else {
                    i = 0;
                    numValueOf = null;
                }
                if (numValueOf != null && numValueOf.intValue() == 2) {
                    return "更新中";
                }
                Context contextLIZJ = C840820Wrt.LIZJ();
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(i);
                if (iIntValue == 4) {
                    str = "期";
                } else {
                    str = "集";
                }
                objArr[1] = str;
                String string = contextLIZJ.getString(R.string.__res_0x7f115dc1, objArr);
                Intrinsics.checkNotNull(string);
                return string;
            }
        }, "DurationConfig");
        return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d25ff);
    }
}
