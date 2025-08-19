package X;

import Y.AObjectS526S0100000_49;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.feed.IFeedActionCallback;
import com.bytedance.android.livesdk.feed.dislike.DislikeApi;
import com.bytedance.android.livesdk.feed.drawerfeed.viewholder.DrawerHistoryItemViewHolder;
import com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabRepository;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.feed.LiveRoomListDataSource;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0BEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C288960BEd {
    public final C0BEM LIZ;
    public final IFeedActionCallback LIZIZ;
    public final InterfaceC2284511ENi LIZJ;
    public final NewTabRepository LIZLLL;
    public final LiveRoomListDataSource LJ;
    public final C0B2W LJFF = new C0B2W((DislikeApi) LiveClient.get().getService(DislikeApi.class));
    public final C0BEW LJI;
    public final String LJII;
    public final Fragment LJIIIIZZ;
    public final InterfaceC2283991ELi LJIIIZ;
    public final Function0<Unit> LJIIJ;

    /* JADX WARN: Type inference failed for: r12v0, types: [X.0BHZ] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0BEu] */
    public final C0BHZ LIZ(final C0AOJ c0aoj) {
        final HashMap map = new HashMap();
        Integer numValueOf = Integer.valueOf(R.layout.__res_0x7f0d3ca5);
        final C0B2W c0b2w = this.LJFF;
        final InterfaceC2284511ENi interfaceC2284511ENi = this.LIZJ;
        final NewTabRepository newTabRepository = this.LIZLLL;
        final LiveRoomListDataSource liveRoomListDataSource = this.LJ;
        map.put(numValueOf, new C0B4K() { // from class: X.0BEP
            /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r14, java.lang.Object[] r15) throws java.lang.Throwable {
                /*
                    r13 = this;
                    X.0BEd r2 = r13.LIZ
                    X.0B2W r5 = r2
                    X.1ENi r6 = r3
                    X.1EOf r8 = r4
                    X.0Ajb r9 = r5
                    r2.getClass()
                    android.content.Context r0 = r14.getContext()
                    android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573925(0x7f0d3ca5, float:1.8773603E38)
                    r1 = 0
                    android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r3, r0, r14, r1)
                    int r0 = r15.length
                    r3 = 0
                    if (r0 <= 0) goto L61
                    r1 = r15[r1]
                    boolean r0 = r1 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L61
                    X.0BEt r1 = (X.InterfaceC289120BEt) r1
                    com.bytedance.android.livesdk.feed.feed.FeedDataKey r7 = r1.LIZ()
                L2d:
                    int r1 = r15.length
                    r0 = 1
                    if (r1 <= r0) goto L5f
                    r10 = r15[r0]
                    boolean r0 = r10 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L5f
                    io.reactivex.subjects.PublishSubject r10 = (io.reactivex.subjects.PublishSubject) r10
                L39:
                    int r1 = r15.length
                    r0 = 2
                    if (r1 <= r0) goto L41
                    r0 = r15[r0]
                    boolean r0 = r0 instanceof io.reactivex.subjects.PublishSubject
                L41:
                    int r1 = r15.length
                    r0 = 3
                    if (r1 <= r0) goto L49
                    r0 = r15[r0]
                    boolean r0 = r0 instanceof io.reactivex.subjects.PublishSubject
                L49:
                    int r1 = r15.length
                    r0 = 4
                    if (r1 <= r0) goto L5d
                    r11 = r15[r0]
                    boolean r0 = r11 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L5d
                    io.reactivex.subjects.PublishSubject r11 = (io.reactivex.subjects.PublishSubject) r11
                L55:
                    X.0B3j r3 = new X.0B3j
                    X.0BEM r12 = r2.LIZ
                    r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                    return r3
                L5d:
                    r11 = r3
                    goto L55
                L5f:
                    r10 = r3
                    goto L39
                L61:
                    r7 = r3
                    goto L2d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0BEP.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        Integer numValueOf2 = Integer.valueOf(R.layout.__res_0x7f0d3b5e);
        final C0B2W c0b2w2 = this.LJFF;
        final InterfaceC2284511ENi interfaceC2284511ENi2 = this.LIZJ;
        final NewTabRepository newTabRepository2 = this.LIZLLL;
        final LiveRoomListDataSource liveRoomListDataSource2 = this.LJ;
        map.put(numValueOf2, new C0B4K() { // from class: X.0BEN
            /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x006d  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r16, java.lang.Object[] r17) throws java.lang.Throwable {
                /*
                    r15 = this;
                    X.0BEd r1 = r15.LIZ
                    X.0B2W r5 = r2
                    X.1ENi r6 = r3
                    X.1EOf r8 = r4
                    X.0Ajb r9 = r5
                    r1.getClass()
                    r12 = r16
                    android.content.Context r0 = r12.getContext()
                    android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573598(0x7f0d3b5e, float:1.877294E38)
                    r2 = 0
                    android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r3, r0, r12, r2)
                    r3 = r17
                    int r0 = r3.length
                    r13 = 0
                    if (r0 <= 0) goto L6d
                    r2 = r3[r2]
                    boolean r0 = r2 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L6d
                    X.0BEt r2 = (X.InterfaceC289120BEt) r2
                    com.bytedance.android.livesdk.feed.feed.FeedDataKey r7 = r2.LIZ()
                L31:
                    int r2 = r3.length
                    r0 = 1
                    if (r2 <= r0) goto L6b
                    r10 = r3[r0]
                    boolean r0 = r10 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L6b
                    io.reactivex.subjects.PublishSubject r10 = (io.reactivex.subjects.PublishSubject) r10
                L3d:
                    int r2 = r3.length
                    r0 = 2
                    if (r2 <= r0) goto L45
                    r0 = r3[r0]
                    boolean r0 = r0 instanceof io.reactivex.subjects.PublishSubject
                L45:
                    int r2 = r3.length
                    r0 = 3
                    if (r2 <= r0) goto L4d
                    r0 = r3[r0]
                    boolean r0 = r0 instanceof io.reactivex.subjects.PublishSubject
                L4d:
                    int r2 = r3.length
                    r0 = 4
                    if (r2 <= r0) goto L69
                    r11 = r3[r0]
                    boolean r0 = r11 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L69
                    io.reactivex.subjects.PublishSubject r11 = (io.reactivex.subjects.PublishSubject) r11
                L59:
                    X.0BEM r0 = r1.LIZ
                    if (r0 == 0) goto L61
                    java.util.Map r13 = r0.OM()
                L61:
                    X.0B3g r3 = new X.0B3g
                    X.0BEM r14 = r1.LIZ
                    r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
                    return r3
                L69:
                    r11 = r13
                    goto L59
                L6b:
                    r10 = r13
                    goto L3d
                L6d:
                    r7 = r13
                    goto L31
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0BEN.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        Integer numValueOf3 = Integer.valueOf(R.layout.__res_0x7f0d4231);
        final IFeedActionCallback iFeedActionCallback = this.LIZIZ;
        map.put(numValueOf3, new C0B4K() { // from class: X.0BEk
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup viewGroup, Object[] objArr) {
                return new C0BFG(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d4231, viewGroup, false), iFeedActionCallback);
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d3b5b), new C0B4K() { // from class: X.0BEo
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup viewGroup, Object[] objArr) {
                return new C0BF8(viewGroup, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3b5b, viewGroup, false));
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d3b5a), new C0B4K() { // from class: X.0BEm
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup viewGroup, Object[] objArr) {
                return new C0BF7(viewGroup, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3b5a, viewGroup, false));
            }
        });
        Integer numValueOf4 = Integer.valueOf(R.layout.__res_0x7f0d3b6e);
        final ?? r1 = new InterfaceC2284941EOz() { // from class: X.0BEu
            @Override // X.InterfaceC2284941EOz
            public final void LIZ() {
            }
        };
        map.put(numValueOf4, new C0B4K() { // from class: X.0BEg
            /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r12, java.lang.Object[] r13) throws java.lang.Throwable {
                /*
                    r11 = this;
                    X.1EOz r9 = r1
                    r10 = r12
                    android.content.Context r0 = r10.getContext()
                    android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573614(0x7f0d3b6e, float:1.8772972E38)
                    r1 = 0
                    android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r0, r10, r1)
                    int r0 = r13.length
                    r2 = 0
                    if (r0 <= 0) goto L57
                    r1 = r13[r1]
                    boolean r0 = r1 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L57
                    X.0BEt r1 = (X.InterfaceC289120BEt) r1
                    com.bytedance.android.livesdk.feed.feed.FeedDataKey r5 = r1.LIZ()
                    X.0B8Y r4 = r1.LIZIZ()
                L27:
                    int r1 = r13.length
                    r0 = 2
                    if (r1 <= r0) goto L55
                    r6 = r13[r0]
                    boolean r0 = r6 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L55
                    io.reactivex.subjects.PublishSubject r6 = (io.reactivex.subjects.PublishSubject) r6
                L33:
                    int r1 = r13.length
                    r0 = 3
                    if (r1 <= r0) goto L53
                    r7 = r13[r0]
                    boolean r0 = r7 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L53
                    io.reactivex.subjects.PublishSubject r7 = (io.reactivex.subjects.PublishSubject) r7
                L3f:
                    int r1 = r13.length
                    r0 = 4
                    if (r1 <= r0) goto L51
                    r8 = r13[r0]
                    boolean r0 = r8 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L51
                    io.reactivex.subjects.PublishSubject r8 = (io.reactivex.subjects.PublishSubject) r8
                L4b:
                    X.1EP1 r2 = new X.1EP1
                    r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                    return r2
                L51:
                    r8 = r2
                    goto L4b
                L53:
                    r7 = r2
                    goto L3f
                L55:
                    r6 = r2
                    goto L33
                L57:
                    r4 = r2
                    r5 = r2
                    goto L27
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C288990BEg.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d4230), new C0B4K() { // from class: X.0BEl
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup viewGroup, Object[] objArr) {
                return new C0BF5(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d4230, viewGroup, false));
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d422f), new C0B4K() { // from class: X.0BEn
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup viewGroup, Object[] objArr) {
                return new C289090BEq(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d422f, viewGroup, false));
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d3cab), new C0B4K() { // from class: X.0BEc
            /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r5, java.lang.Object[] r6) throws java.lang.Throwable {
                /*
                    r4 = this;
                    int r0 = r6.length
                    r2 = 0
                    if (r0 <= 0) goto L3f
                    r1 = r6[r2]
                    boolean r0 = r1 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L3f
                    X.0BEt r1 = (X.InterfaceC289120BEt) r1
                    X.0B8Y r3 = r1.LIZIZ()
                L10:
                    android.content.Context r0 = r5.getContext()
                    android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573931(0x7f0d3cab, float:1.8773615E38)
                    android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r0, r5, r2)
                    com.bytedance.android.live.core.setting.SettingKey<java.lang.Integer> r0 = com.bytedance.android.livesdk.feed.setting.LiveFeedSettings.DOUYIN_LIVE_FEED_TOP_HINT
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    int r0 = r0.intValue()
                    if (r0 != 0) goto L39
                    r0 = 2131407534(0x7f0ab2ae, float:1.8436122E38)
                    android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
                    r0 = 8
                    r1.setVisibility(r0)
                L39:
                    X.0B3L r0 = new X.0B3L
                    r0.<init>(r2, r3)
                    return r0
                L3f:
                    r3 = 0
                    goto L10
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C288950BEc.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        Integer numValueOf5 = Integer.valueOf(R.layout.__res_0x7f0d3ca4);
        final C0B2W c0b2w3 = this.LJFF;
        final InterfaceC2284511ENi interfaceC2284511ENi3 = this.LIZJ;
        final NewTabRepository newTabRepository3 = this.LIZLLL;
        final LiveRoomListDataSource liveRoomListDataSource3 = this.LJ;
        map.put(numValueOf5, new C0B4K(c0b2w3, interfaceC2284511ENi3, newTabRepository3, liveRoomListDataSource3) { // from class: X.0BEX
            public final /* synthetic */ InterfaceC2284511ENi LIZ;
            public final /* synthetic */ InterfaceC2284741EOf LIZIZ;

            {
                this.LIZ = interfaceC2284511ENi3;
                this.LIZIZ = newTabRepository3;
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r10, java.lang.Object[] r11) throws java.lang.Throwable {
                /*
                    r9 = this;
                    X.1ENi r4 = r9.LIZ
                    X.1EOf r6 = r9.LIZIZ
                    android.content.Context r0 = r10.getContext()
                    android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573924(0x7f0d3ca4, float:1.8773601E38)
                    r1 = 0
                    android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r0, r10, r1)
                    int r0 = r11.length
                    r2 = 0
                    if (r0 <= 0) goto L56
                    r1 = r11[r1]
                    boolean r0 = r1 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L56
                    X.0BEt r1 = (X.InterfaceC289120BEt) r1
                    com.bytedance.android.livesdk.feed.feed.FeedDataKey r5 = r1.LIZ()
                L24:
                    int r1 = r11.length
                    r0 = 1
                    if (r1 <= r0) goto L2c
                    r0 = r11[r0]
                    boolean r0 = r0 instanceof io.reactivex.subjects.PublishSubject
                L2c:
                    int r1 = r11.length
                    r0 = 2
                    if (r1 <= r0) goto L54
                    r7 = r11[r0]
                    boolean r0 = r7 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L54
                    io.reactivex.subjects.PublishSubject r7 = (io.reactivex.subjects.PublishSubject) r7
                L38:
                    int r1 = r11.length
                    r0 = 3
                    if (r1 <= r0) goto L52
                    r8 = r11[r0]
                    boolean r0 = r8 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L52
                    io.reactivex.subjects.PublishSubject r8 = (io.reactivex.subjects.PublishSubject) r8
                L44:
                    int r1 = r11.length
                    r0 = 4
                    if (r1 <= r0) goto L4c
                    r0 = r11[r0]
                    boolean r0 = r0 instanceof io.reactivex.subjects.PublishSubject
                L4c:
                    X.1EP4 r2 = new X.1EP4
                    r2.<init>(r3, r4, r5, r6, r7, r8)
                    return r2
                L52:
                    r8 = r2
                    goto L44
                L54:
                    r7 = r2
                    goto L38
                L56:
                    r5 = r2
                    goto L24
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0BEX.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        Integer numValueOf6 = Integer.valueOf(R.layout.__res_0x7f0d3b5f);
        final C0B2W c0b2w4 = this.LJFF;
        final InterfaceC2284511ENi interfaceC2284511ENi4 = this.LIZJ;
        final NewTabRepository newTabRepository4 = this.LIZLLL;
        final LiveRoomListDataSource liveRoomListDataSource4 = this.LJ;
        map.put(numValueOf6, new C0B4K() { // from class: X.0BEV
            /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0078  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r18, java.lang.Object[] r19) throws java.lang.Throwable {
                /*
                    r17 = this;
                    r0 = r17
                    X.0BEd r1 = r0.LIZ
                    X.0B2W r6 = r2
                    X.1ENi r7 = r3
                    X.1EOf r9 = r4
                    X.0Ajb r10 = r5
                    r1.getClass()
                    r4 = r18
                    android.content.Context r0 = r4.getContext()
                    android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573599(0x7f0d3b5f, float:1.8772942E38)
                    r2 = 0
                    android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r3, r0, r4, r2)
                    r3 = r19
                    int r0 = r3.length
                    r4 = 0
                    if (r0 <= 0) goto L7e
                    r2 = r3[r2]
                    boolean r0 = r2 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L7e
                    X.0BEt r2 = (X.InterfaceC289120BEt) r2
                    com.bytedance.android.livesdk.feed.feed.FeedDataKey r8 = r2.LIZ()
                L33:
                    int r2 = r3.length
                    r0 = 1
                    if (r2 <= r0) goto L7c
                    r11 = r3[r0]
                    boolean r0 = r11 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L7c
                    io.reactivex.subjects.PublishSubject r11 = (io.reactivex.subjects.PublishSubject) r11
                L3f:
                    int r2 = r3.length
                    r0 = 2
                    if (r2 <= r0) goto L7a
                    r13 = r3[r0]
                    boolean r0 = r13 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L7a
                    io.reactivex.subjects.PublishSubject r13 = (io.reactivex.subjects.PublishSubject) r13
                L4b:
                    int r2 = r3.length
                    r0 = 3
                    if (r2 <= r0) goto L78
                    r14 = r3[r0]
                    boolean r0 = r14 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L78
                    io.reactivex.subjects.PublishSubject r14 = (io.reactivex.subjects.PublishSubject) r14
                L57:
                    int r2 = r3.length
                    r0 = 4
                    if (r2 <= r0) goto L76
                    r12 = r3[r0]
                    boolean r0 = r12 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L76
                    io.reactivex.subjects.PublishSubject r12 = (io.reactivex.subjects.PublishSubject) r12
                L63:
                    X.0BEM r0 = r1.LIZ
                    if (r0 == 0) goto L6a
                    r0.OM()
                L6a:
                    X.0BFD r4 = new X.0BFD
                    X.0BEM r15 = r1.LIZ
                    X.0BEW r0 = r1.LJI
                    r16 = r0
                    r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                    return r4
                L76:
                    r12 = r4
                    goto L63
                L78:
                    r14 = r4
                    goto L57
                L7a:
                    r13 = r4
                    goto L4b
                L7c:
                    r11 = r4
                    goto L3f
                L7e:
                    r8 = r4
                    goto L33
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0BEV.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        Integer numValueOf7 = Integer.valueOf(R.layout.__res_0x7f0d3b5d);
        final C0B2W c0b2w5 = this.LJFF;
        final InterfaceC2284511ENi interfaceC2284511ENi5 = this.LIZJ;
        final NewTabRepository newTabRepository5 = this.LIZLLL;
        final LiveRoomListDataSource liveRoomListDataSource5 = this.LJ;
        final IFeedActionCallback iFeedActionCallback2 = this.LIZIZ;
        map.put(numValueOf7, new C0B4K() { // from class: X.0BEO
            /* JADX WARN: Removed duplicated region for block: B:32:0x0079  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x007c  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
            @Override // X.C0B4K
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0BF6 LIZ(android.view.ViewGroup r18, java.lang.Object[] r19) throws java.lang.Throwable {
                /*
                    r17 = this;
                    r0 = r17
                    X.0BEd r1 = r0.LIZ
                    X.0B2W r5 = r2
                    X.1ENi r6 = r3
                    X.1EOf r8 = r4
                    X.0Ajb r9 = r5
                    com.bytedance.android.livesdk.feed.IFeedActionCallback r15 = r6
                    r1.getClass()
                    r12 = r18
                    android.content.Context r0 = r12.getContext()
                    android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r0)
                    r0 = 2131573597(0x7f0d3b5d, float:1.8772938E38)
                    r2 = 0
                    android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r3, r0, r12, r2)
                    r3 = r19
                    int r0 = r3.length
                    r16 = 0
                    if (r0 <= 0) goto L7f
                    r2 = r3[r2]
                    boolean r0 = r2 instanceof X.InterfaceC289120BEt
                    if (r0 == 0) goto L7f
                    X.0BEt r2 = (X.InterfaceC289120BEt) r2
                    com.bytedance.android.livesdk.feed.feed.FeedDataKey r7 = r2.LIZ()
                L36:
                    int r2 = r3.length
                    r0 = 1
                    if (r2 <= r0) goto L7c
                    r10 = r3[r0]
                    boolean r0 = r10 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L7c
                    io.reactivex.subjects.PublishSubject r10 = (io.reactivex.subjects.PublishSubject) r10
                L42:
                    int r2 = r3.length
                    r0 = 2
                    if (r2 <= r0) goto L4a
                    r0 = r3[r0]
                    boolean r0 = r0 instanceof io.reactivex.subjects.PublishSubject
                L4a:
                    int r2 = r3.length
                    r0 = 3
                    if (r2 <= r0) goto L52
                    r0 = r3[r0]
                    boolean r0 = r0 instanceof io.reactivex.subjects.PublishSubject
                L52:
                    int r2 = r3.length
                    r0 = 4
                    if (r2 <= r0) goto L79
                    r11 = r3[r0]
                    boolean r0 = r11 instanceof io.reactivex.subjects.PublishSubject
                    if (r0 == 0) goto L79
                    io.reactivex.subjects.PublishSubject r11 = (io.reactivex.subjects.PublishSubject) r11
                L5e:
                    X.0BEM r0 = r1.LIZ
                    if (r0 == 0) goto L76
                    java.util.Map r13 = r0.OM()
                L66:
                    X.0B7H r3 = new X.0B7H
                    X.0BEM r14 = r1.LIZ
                    X.1ELi r0 = r1.LJIIIZ
                    if (r0 == 0) goto L72
                    X.0B7L r16 = r0.LIZJ()
                L72:
                    r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                    return r3
                L76:
                    r13 = r16
                    goto L66
                L79:
                    r11 = r16
                    goto L5e
                L7c:
                    r10 = r16
                    goto L42
                L7f:
                    r7 = r16
                    goto L36
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0BEO.LIZ(android.view.ViewGroup, java.lang.Object[]):X.0BF6");
            }
        });
        map.put(Integer.valueOf(R.layout.__res_0x7f0d3b4e), new C0B4K() { // from class: X.0BEj
            @Override // X.C0B4K
            public final C0BF6 LIZ(ViewGroup viewGroup, Object[] objArr) {
                C288960BEd c288960BEd = this.LIZ;
                c288960BEd.getClass();
                return new DrawerHistoryItemViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3b4e, viewGroup, false), c288960BEd.LJIIIIZZ.getLifecycle(), c288960BEd.LJIIIZ);
            }
        });
        final InterfaceC2284511ENi interfaceC2284511ENi6 = this.LIZJ;
        final C0BEM c0bem = this.LIZ;
        final String str = this.LJII;
        final Function0<Unit> function0 = this.LJIIJ;
        return new C1ENQ(c0aoj, map, interfaceC2284511ENi6, c0bem, str, function0) { // from class: X.0BHZ
            public final C0BEM G;
            public final String H;
            public final Function0<Unit> I;

            @Override // X.C1ENT
            public final int LLLLLL() {
                String str2 = this.H;
                if (str2 == null || !str2.equals("vs_drawer")) {
                    return R.layout.__res_0x7f0d3b53;
                }
                return R.layout.__res_0x7f0d3b70;
            }

            @Override // X.C1ENT
            public final C289740BHd LLLLLILLIL(ViewGroup viewGroup) {
                if (RoomContext.vo1() != null && RoomContext.vo1().LLFZ() && RoomContext.vo1().Tn1()) {
                    return new C289740BHd(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3900, viewGroup, false));
                }
                return new C289740BHd(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d38ff, viewGroup, false));
            }

            @Override // X.C1ENQ
            public final int LLLLLZL(int i) {
                RoomContext roomContextVo1 = RoomContext.vo1();
                if (i != 14 && i != 1) {
                    if (i == 23) {
                        return R.layout.__res_0x7f0d3b5b;
                    }
                    if (i != 16 && i != 15) {
                        if (i != 3) {
                            if (i != 6) {
                                if (i != 19) {
                                    if (i != 24) {
                                        if (i == 27) {
                                            return R.layout.__res_0x7f0d3b5d;
                                        }
                                        if (i == 10000001) {
                                            return R.layout.__res_0x7f0d3b4e;
                                        }
                                        switch (i) {
                                            case 1001:
                                                return R.layout.__res_0x7f0d3b6e;
                                            case 1002:
                                                return R.layout.__res_0x7f0d4230;
                                            case 1003:
                                                return R.layout.__res_0x7f0d4231;
                                            case 1004:
                                                return R.layout.__res_0x7f0d3cab;
                                            default:
                                                return -8888;
                                        }
                                    }
                                    return R.layout.__res_0x7f0d3b5a;
                                }
                                return R.layout.__res_0x7f0d37cb;
                            }
                            return R.layout.__res_0x7f0d3b6e;
                        }
                        return R.layout.__res_0x7f0d3ca4;
                    }
                    return R.layout.__res_0x7f0d3b5f;
                }
                if (roomContextVo1 != null && roomContextVo1.Tn1()) {
                    return R.layout.__res_0x7f0d3b5d;
                }
                if (this.G.OF()) {
                    return R.layout.__res_0x7f0d3b5e;
                }
                return R.layout.__res_0x7f0d3ca5;
            }

            @Override // X.C1ENQ, X.C1ENT, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
                VSRoomLog vSRoomLogLIZIZ;
                super.onViewAttachedToWindow(viewHolder);
                if (viewHolder instanceof C0BFD) {
                    C0BFD c0bfd = (C0BFD) viewHolder;
                    VSRoomLog vSRoomLogBuildVSRoomLog = null;
                    if (c0bfd.k != null) {
                        HashMap map2 = new HashMap();
                        map2.put("drawer_page", "homepage_hot");
                        map2.put("enter_from_merge", "drawer_hot");
                        map2.put("enter_method", "drawer_cover");
                        map2.put("order", String.valueOf(c0bfd.i));
                        Episode episode = c0bfd.k;
                        if (episode != null) {
                            VSRoomLog.LJJIL.getClass();
                            vSRoomLogLIZIZ = VSRoomLog.Companion.LIZIZ(episode);
                        } else {
                            vSRoomLogLIZIZ = null;
                        }
                        C0BEW c0bew = c0bfd.j;
                        if (c0bew != null) {
                            ((C1EMZ) c0bew).H.getDataCenter();
                        }
                        C18490075x.LIZJ.LIZLLL("vs_video_show", map2, vSRoomLogLIZIZ);
                    }
                    if (c0bfd.l != null) {
                        HashMap map3 = new HashMap();
                        map3.put("drawer_page", "homepage_hot");
                        map3.put("enter_from_merge", "drawer_hot");
                        map3.put("enter_method", "drawer_cover");
                        map3.put("order", String.valueOf(c0bfd.i));
                        Room room = c0bfd.l;
                        if (room != null) {
                            vSRoomLogBuildVSRoomLog = VSRoomLog.LJJIL.buildVSRoomLog(room);
                        }
                        C0BEW c0bew2 = c0bfd.j;
                        if (c0bew2 != null) {
                            ((C1EMZ) c0bew2).H.getDataCenter();
                        }
                        C18490075x.LIZJ.LIZLLL("vs_livesdk_live_show", map3, vSRoomLogBuildVSRoomLog);
                    }
                }
                if (viewHolder.getLayoutPosition() == 0) {
                    this.I.invoke();
                }
            }

            @Override // X.C1ENT
            public final void LLLLLLLLL(int i, RecyclerView.ViewHolder viewHolder) {
                super.LLLLLLLLL(i, viewHolder);
                if (viewHolder instanceof C0BHY) {
                    ((C0BHY) viewHolder).bind();
                }
            }

            @Override // X.C1ENT
            public final RecyclerView.ViewHolder LLLLLJIL(int i, ViewGroup viewGroup) throws Throwable {
                RoomContext roomContextVo1 = RoomContext.vo1();
                if (roomContextVo1 != null && roomContextVo1.LLFZ() && roomContextVo1.Tn1() && i == -1091576149) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3b54, viewGroup, false);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundColor(0);
                    return new C0BHY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
                }
                return super.LLLLLJIL(i, viewGroup);
            }

            {
                super(c0aoj == null ? new C289730BHc() : c0aoj, map, interfaceC2284511ENi6);
                this.G = c0bem;
                this.H = str;
                this.I = function0;
            }
        };
    }

    public C288960BEd(C0BEM c0bem, C0BEW c0bew, String str, IFeedActionCallback iFeedActionCallback, Fragment fragment, InterfaceC2283991ELi interfaceC2283991ELi, AObjectS526S0100000_49 aObjectS526S0100000_49) {
        C773800UGx.LIZ.getClass();
        this.LIZJ = C773800UGx.LIZ();
        boolean z = C289490BGe.LIZLLL;
        this.LIZLLL = C0B4J.LIZ();
        this.LJ = LiveRoomListDataSource.LIZIZ;
        this.LIZ = c0bem;
        this.LIZIZ = iFeedActionCallback;
        this.LJI = c0bew;
        this.LJII = str;
        this.LJIIIIZZ = fragment;
        this.LJIIIZ = interfaceC2283991ELi;
        this.LJIIJ = aObjectS526S0100000_49;
    }
}
