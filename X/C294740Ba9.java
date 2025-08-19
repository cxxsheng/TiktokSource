package X;

import X.C0BYJ;
import X.C0BYL;
import X.C0C58;
import X.C12M5;
import X.C294150BYc;
import X.C294740Ba9;
import X.C311760C3v;
import X.InterfaceC294680Ba3;
import X.InterfaceC294910BaQ;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.viewbinder.ApplyTitlePanelType;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.model.GetInfoBeforeAddPriceResponse;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListSource;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListType;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.IWaitingListResult;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS8S0101100_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ba9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294740Ba9 extends C1627510sLS {
    public static final /* synthetic */ int x = 0;
    public long f;
    public long g;
    public final MutableLiveData<IText> i;
    public final IRoom j;
    public final MutableLiveData<Integer> k;
    public final MutableLiveData<IWaitingListUser> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<List<Object>> f1414m;
    public final MutableLiveData<GetInfoBeforeAddPriceResponse> n;
    public final MutableLiveData<Boolean> o;
    public final MutableLiveData<Boolean> p;
    public final MutableLiveData<Integer> q;
    public final MutableLiveData<Integer> r;
    public final CompositeDisposable s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1415t;
    public Pair<Integer, Integer> u;
    public long v;
    public long w;
    public String b = "";
    public final C294150BYc c = new C294150BYc(0);
    public final C294150BYc d = new C294150BYc(1);
    public boolean e = true;
    public final List<IWaitingListUser> h = new ArrayList();

    public final long al1() {
        if (this.l.getValue() != null) {
            IWaitingListUser value = this.l.getValue();
            if (value == null) {
                return 0L;
            }
            return value.getOffset();
        }
        long j = this.v;
        if (j == 0) {
            return 0L;
        }
        return j;
    }

    public final long bl1() {
        if (this.l.getValue() != null) {
            IWaitingListUser value = this.l.getValue();
            if (value == null) {
                return 0L;
            }
            return value.getPaidAmount();
        }
        long j = this.w;
        if (j == 0) {
            return 0L;
        }
        return j;
    }

    public final int fl1() {
        GetInfoBeforeAddPriceResponse value = this.n.getValue();
        if (value != null && ((int) value.getRankAfterAddPrice()) > 0) {
            GetInfoBeforeAddPriceResponse value2 = this.n.getValue();
            if (value2 == null) {
                return 0;
            }
            return (int) value2.getRankAfterAddPrice();
        }
        return ((int) this.g) + 1;
    }

    public final int el1() {
        InterfaceC294910BaQ widget;
        InterfaceC294680Ba3 interfaceC294680Ba3PaidLinkMicContext;
        InterfaceC294910BaQ widget2;
        long jDK0;
        GetInfoBeforeAddPriceResponse value = this.n.getValue();
        if (value != null && ((int) value.getAddPriceValue()) > 0) {
            GetInfoBeforeAddPriceResponse value2 = this.n.getValue();
            if (value2 == null) {
                return 0;
            }
            jDK0 = value2.getAddPriceValue();
        } else {
            IService service = ServiceManager.getService(IInteractService.class);
            Intrinsics.checkNotNull(service);
            InterfaceC294680Ba3 interfaceC294680Ba3PaidLinkMicContext2 = ((IInteractService) service).paidLinkMicContext();
            if (interfaceC294680Ba3PaidLinkMicContext2 == null || (widget = interfaceC294680Ba3PaidLinkMicContext2.getWidget()) == null || widget.DK0() <= 0 || (interfaceC294680Ba3PaidLinkMicContext = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).paidLinkMicContext()) == null || (widget2 = interfaceC294680Ba3PaidLinkMicContext.getWidget()) == null) {
                return 0;
            }
            jDK0 = widget2.DK0();
        }
        return (int) jDK0;
    }

    public C294740Ba9() {
        IRoom value;
        MutableLiveData<IText> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(null);
        this.i = mutableLiveData;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.j = value;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(40);
        this.k = mutableLiveData2;
        MutableLiveData<IWaitingListUser> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(null);
        this.l = mutableLiveData3;
        MutableLiveData<List<Object>> mutableLiveData4 = new MutableLiveData<>();
        mutableLiveData4.setValue(null);
        this.f1414m = mutableLiveData4;
        MutableLiveData<GetInfoBeforeAddPriceResponse> mutableLiveData5 = new MutableLiveData<>();
        mutableLiveData5.setValue(null);
        this.n = mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>();
        this.o = mutableLiveData6;
        this.p = mutableLiveData6;
        MutableLiveData<Integer> mutableLiveData7 = new MutableLiveData<>();
        this.q = mutableLiveData7;
        this.r = mutableLiveData7;
        this.s = new CompositeDisposable();
        this.u = new Pair<>(0, 0);
    }

    public final String dl1() {
        Long lValueOf;
        IWaitingListUser value;
        IWaitingListUser value2 = this.l.getValue();
        Long lValueOf2 = null;
        if (value2 != null) {
            lValueOf = Long.valueOf(value2.getOffset());
        } else {
            lValueOf = null;
        }
        if (lValueOf == null || ((value = this.l.getValue()) != null && value.getOffset() == 0)) {
            long j = this.v;
            if (j != 0) {
                return String.valueOf(j);
            }
            IWaitingListUser iWaitingListUser = C0C58.LJIIL().LJJJI;
            if (iWaitingListUser == null || Long.valueOf(iWaitingListUser.getOffset()) == null) {
                return null;
            }
            IWaitingListUser iWaitingListUser2 = C0C58.LJIIL().LJJJI;
            if (iWaitingListUser2 != null && iWaitingListUser2.getOffset() == 0) {
                return null;
            }
            IWaitingListUser iWaitingListUser3 = C0C58.LJIIL().LJJJI;
            if (iWaitingListUser3 != null) {
                lValueOf2 = Long.valueOf(iWaitingListUser3.getOffset());
            }
            return String.valueOf(lValueOf2);
        }
        IWaitingListUser value3 = this.l.getValue();
        if (value3 != null) {
            lValueOf2 = Long.valueOf(value3.getOffset());
        }
        return String.valueOf(lValueOf2);
    }

    public final List<String> gl1(List<? extends IWaitingListUser> list) {
        String idString;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance((FlexModel) it.next());
                Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser");
                IBaseUser userFlex = ((IWaitingListUser) flexOriginInstance).getUserFlex();
                if (userFlex != null) {
                    idString = userFlex.getIdString();
                } else {
                    idString = null;
                }
                arrayList.add(idString);
            }
        }
        return arrayList;
    }

    public final void cl1(int i, Function0 function0, long j) {
        long roomId;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkAudienceApi linkAudienceApi = (LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class);
        IRoom iRoom = this.j;
        if (iRoom != null) {
            roomId = iRoom.getRoomId();
        } else {
            roomId = 0;
        }
        Single<C12M5<GetInfoBeforeAddPriceResponse>> infoBeforeAddPrice = linkAudienceApi.getInfoBeforeAddPrice(roomId, i, j);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(infoBeforeAddPrice.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS8S0101100_6(this, i, jCurrentTimeMillis, 2), 110), new AConsumerS94S0100000_6((Function1) new ALambdaS8S0101100_6(function0, (Function0<Unit>) i, (int) jCurrentTimeMillis, 3L), 110)), this.s);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void hl1(final int r22, final int r23, final int r24, final int r25, long r26) {
        /*
            r21 = this;
            r6 = r21
            long r19 = r6.bl1()
            long r11 = java.lang.System.currentTimeMillis()
            kotlin.properties.ReadOnlyProperty r2 = X.C0Q6W.LLJILJIL
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C0Q6W.LIZ
            r0 = 133(0x85, float:1.86E-43)
            r1 = r1[r0]
            r0 = 0
            java.lang.Object r0 = r2.getValue(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r8 = r23
            if (r0 == 0) goto L8f
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = r6.j
            java.text.SimpleDateFormat r0 = com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt.LIZ
            r3 = 1
            if (r1 == 0) goto L8f
            com.bytedance.android.livesdk.link.model.ILinkerDetail r0 = r1.getLinkerDetail()
            if (r0 == 0) goto L8f
            java.util.List r2 = r0.getPlayModes()
            if (r2 == 0) goto L8f
            r0 = 11
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r0 = r2.contains(r0)
            if (r0 != r3) goto L8f
            r18 = 1
        L42:
            com.bytedance.android.live.network.LiveClient r1 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi> r0 = com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi.class
            java.lang.Object r13 = r1.getService(r0)
            com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi r13 = (com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi) r13
            r7 = r22
            long r0 = (long) r7
            r14 = r26
            r16 = r0
            io.reactivex.Single r1 = r13.increasePriceApply(r14, r16, r18, r19)
            X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
            X.0aal r0 = new X.0aal
            r0.<init>()
            io.reactivex.Single r4 = r1.compose(r0)
            com.bytedance.android.live.liveinteract.linkpanel.vm.GuestApplyViewModel$normalPaidLinkMicAddPrice$1 r5 = new com.bytedance.android.live.liveinteract.linkpanel.vm.GuestApplyViewModel$normalPaidLinkMicAddPrice$1
            r9 = r25
            r10 = r24
            r5.<init>()
            Y.AConsumerS94S0100000_6 r3 = new Y.AConsumerS94S0100000_6
            r0 = 110(0x6e, float:1.54E-43)
            r3.<init>(r5, r0)
            kotlin.jvm.internal.ALambdaS8S0101100_6 r2 = new kotlin.jvm.internal.ALambdaS8S0101100_6
            r10 = 4
            r5 = r2
            r6 = r6
            r7 = r8
            r8 = r11
            r5.<init>(r6, r7, r8, r10)
            Y.AConsumerS94S0100000_6 r1 = new Y.AConsumerS94S0100000_6
            r0 = 110(0x6e, float:1.54E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            io.reactivex.disposables.CompositeDisposable r0 = r6.s
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
            return
        L8f:
            r18 = r8
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C294740Ba9.hl1(int, int, int, int, long):void");
    }

    public static void Zk1(final C294740Ba9 c294740Ba9, boolean z, final IRoom iRoom, String str, int i, boolean z2, int i2) {
        int iOrdinal;
        long id;
        long jLIZLLL;
        final boolean z3 = z2;
        int iOrdinal2 = i;
        String str2 = str;
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        if ((i2 & 8) != 0) {
            iOrdinal2 = WaitingListType.UNKNOWN.ordinal();
        }
        if ((i2 & 16) != 0) {
            iOrdinal = WaitingListSource.AUDIENCE_PANEL.ordinal();
        } else {
            iOrdinal = 0;
        }
        if ((i2 & 32) != 0) {
            z3 = false;
        }
        if (z) {
            c294740Ba9.b = "";
        }
        if ((c294740Ba9.e || z) && iRoom != null) {
            if (!c294740Ba9.f1415t || z3) {
                c294740Ba9.f1415t = true;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
                if (iRoom != null) {
                    id = iRoom.getId();
                } else {
                    id = 0;
                }
                C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
                if (c0bz7LIZ != null && c0bz7LIZ.LIZIZ()) {
                    C0BZ7 c0bz7LIZ2 = C671040QDr.LIZ();
                    if (c0bz7LIZ2 != null) {
                        jLIZLLL = c0bz7LIZ2.LIZLLL();
                    } else {
                        jLIZLLL = 10;
                    }
                } else {
                    jLIZLLL = 50;
                }
                Single<C12M5<IWaitingListResult>> waitingList = linkApi.getWaitingList(id, str2, jLIZLLL, iOrdinal2, iOrdinal);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                final int i3 = iOrdinal2;
                RxUtilKt.LIZIZ(waitingList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<C12M5<IWaitingListResult>, Unit>() { // from class: com.bytedance.android.live.liveinteract.linkpanel.vm.GuestApplyViewModel$fetchList$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C12M5<IWaitingListResult> c12m5) {
                        IWaitingListResult iWaitingListResult;
                        int size;
                        boolean z4;
                        InterfaceC294680Ba3 interfaceC294680Ba3PaidLinkMicContext;
                        InterfaceC294910BaQ widget;
                        long j;
                        C12M5<IWaitingListResult> c12m52 = c12m5;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getWaitingList ;; duration == ");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        ALogger.i("panel_first_frame_opt_tag", StringBuilderCache.release(sb));
                        if (c12m52 != null && (iWaitingListResult = c12m52.LIZJ) != null) {
                            long j2 = jCurrentTimeMillis;
                            C294740Ba9 c294740Ba92 = c294740Ba9;
                            boolean z5 = z3;
                            IRoom iRoom2 = iRoom;
                            int waitingListType = i3;
                            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                            String str3 = c12m52.logId;
                            talkRoomBusinessFullLinkMonitor.getClass();
                            TalkRoomBusinessFullLinkMonitor.LJJIZ(j2, str3);
                            C0C58.LJIIL().LJJJIL = iWaitingListResult.getNow();
                            iWaitingListResult.getTotalCount();
                            c294740Ba92.getClass();
                            c294740Ba92.u = new Pair<>(Integer.valueOf((int) iWaitingListResult.getNormalListTotalCount()), Integer.valueOf((int) iWaitingListResult.getPaidListTotalCount()));
                            IText displayText = iWaitingListResult.getDisplayText();
                            if (displayText != null) {
                                LiveData liveData = c294740Ba92.i;
                                FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(displayText);
                                Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.IText");
                                liveData.setValue(flexOriginInstance);
                            }
                            c294740Ba92.k.setValue(Integer.valueOf(iWaitingListResult.getSortType()));
                            long totalCount = iWaitingListResult.getTotalCount();
                            List<IWaitingListUser> waitingUserList = iWaitingListResult.getWaitingUserList();
                            if (waitingUserList != null) {
                                size = waitingUserList.size();
                            } else {
                                size = 0;
                            }
                            if (totalCount > size && c294740Ba92.e && !z5) {
                                if (!C311760C3v.LIZ(iWaitingListResult.getWaitingUserList()) && !C311760C3v.LIZ(c294740Ba92.h)) {
                                    ArrayList arrayList = (ArrayList) c294740Ba92.gl1(c294740Ba92.h);
                                    arrayList.retainAll(c294740Ba92.gl1(iWaitingListResult.getWaitingUserList()));
                                    if (arrayList.size() > 0) {
                                        ((ArrayList) c294740Ba92.h).clear();
                                    }
                                }
                            } else {
                                ((ArrayList) c294740Ba92.h).clear();
                            }
                            List<IWaitingListUser> waitingUserList2 = iWaitingListResult.getWaitingUserList();
                            if (waitingUserList2 != null) {
                                ((ArrayList) c294740Ba92.h).addAll(waitingUserList2);
                            }
                            if (LinkPanelUtilKt.LJJ(iRoom2) && LinkPanelUtilKt.LJJI()) {
                                List<IWaitingListUser> list = c294740Ba92.h;
                                if (list != null) {
                                    Iterator it = ((ArrayList) list).iterator();
                                    j = 0;
                                    while (it.hasNext()) {
                                        if (((IWaitingListUser) it.next()).isAddPrice()) {
                                            j++;
                                        }
                                    }
                                } else {
                                    j = 0;
                                }
                                c294740Ba92.g = j;
                            }
                            if (waitingListType == WaitingListType.UNKNOWN.ordinal()) {
                                waitingListType = iWaitingListResult.getWaitingListType();
                                c294740Ba92.q.setValue(Integer.valueOf(waitingListType));
                            }
                            List<IWaitingListUser> list2 = c294740Ba92.h;
                            boolean hasMore = iWaitingListResult.getHasMore();
                            boolean showPaidListTab = iWaitingListResult.getShowPaidListTab();
                            if (list2 != null && ((ArrayList) list2).isEmpty()) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                if (showPaidListTab && !LinkPanelUtilKt.LJJIFFI()) {
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(new C0BYL(waitingListType, ApplyTitlePanelType.GUEST_APPLY, c294740Ba92.u));
                                    if (waitingListType == WaitingListType.PAID.ordinal()) {
                                        arrayList2.add(new C294150BYc(2));
                                    } else {
                                        arrayList2.add(new Object() { // from class: X.0Ba6
                                        });
                                    }
                                    c294740Ba92.f1414m.setValue(arrayList2);
                                    c294740Ba92.e = hasMore;
                                }
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                Intrinsics.checkNotNull(list2);
                                arrayList3.addAll(list2);
                                if (LinkPanelUtilKt.LJJ(c294740Ba92.j) && LinkPanelUtilKt.LJJI()) {
                                    long j3 = c294740Ba92.g;
                                    if (LinkPanelUtilKt.LJJIL()) {
                                        if (arrayList3.size() > 0) {
                                            arrayList3.add(0, new C0BYJ(false, 3, ApplyTitlePanelType.GUEST_APPLY));
                                        }
                                    } else if (j3 > 0) {
                                        ApplyTitlePanelType applyTitlePanelType = ApplyTitlePanelType.GUEST_APPLY;
                                        arrayList3.add(0, new C0BYJ(true, 1, applyTitlePanelType));
                                        if (arrayList3.size() > c294740Ba92.g + 1) {
                                            arrayList3.add((int) (j3 + 1), new C0BYJ(true, 2, applyTitlePanelType));
                                        }
                                    } else if (arrayList3.size() > 0) {
                                        arrayList3.add(0, new C0BYJ(false, 2, ApplyTitlePanelType.GUEST_APPLY));
                                    }
                                } else if (!showPaidListTab || ((interfaceC294680Ba3PaidLinkMicContext = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).paidLinkMicContext()) != null && (widget = interfaceC294680Ba3PaidLinkMicContext.getWidget()) != null && widget.Cf())) {
                                    if (arrayList3.size() > 0) {
                                        arrayList3.add(0, new C0BYJ(false, 2, ApplyTitlePanelType.GUEST_APPLY));
                                    }
                                } else {
                                    arrayList3.add(0, new C0BYL(waitingListType, ApplyTitlePanelType.GUEST_APPLY, c294740Ba92.u));
                                }
                                if (hasMore) {
                                    arrayList3.add(c294740Ba92.c);
                                } else {
                                    arrayList3.add(c294740Ba92.d);
                                }
                                c294740Ba92.f1414m.setValue(arrayList3);
                                c294740Ba92.e = hasMore;
                            }
                            if ((LinkPanelUtilKt.LJJ(iRoom2) && LinkPanelUtilKt.LJJI()) || c294740Ba92.b.length() == 0) {
                                c294740Ba92.l.setValue(ModelXCastToKt.getFlexOriginInstance(iWaitingListResult.getCurrentUserWaitingInfo()));
                            }
                            String nextCursor = iWaitingListResult.getNextCursor();
                            if (nextCursor != null) {
                                c294740Ba92.b = nextCursor;
                            }
                            if (c294740Ba92.f == 0) {
                                c294740Ba92.f = iWaitingListResult.getTotalCount();
                            }
                        }
                        c294740Ba9.f1415t = false;
                        return Unit.INSTANCE;
                    }
                }, 110), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, c294740Ba9, 36), 110)), c294740Ba9.s);
            }
        }
    }
}
