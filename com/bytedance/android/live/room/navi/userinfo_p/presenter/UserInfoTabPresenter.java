package com.bytedance.android.live.room.navi.userinfo_p.presenter;

import X.AbstractC1609490rsO;
import X.AbstractC1612000rwR;
import X.AbstractC1612520rxH;
import X.AnonymousClass0671;
import X.C07WN;
import X.C0AGY;
import X.C0ZOT;
import X.C15812060x;
import X.C1596210rWy;
import X.C1609510rsQ;
import X.C1611890rwG;
import X.C1612190rwk;
import X.C1612450rxA;
import X.C1614140rzt;
import X.C1614210s00;
import X.C1689206ch;
import X.C2487209i7;
import X.C259880A0h;
import X.C266480APr;
import X.C266810AQy;
import X.C274780Aj3;
import X.C637540Osn;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1596470rXO;
import X.InterfaceC1609480rsN;
import X.InterfaceC1611490rvc;
import X.InterfaceC1612240rwp;
import X.InterfaceC1612480rxD;
import X.InterfaceC1612830rxm;
import X.InterfaceC1616790s4A;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IMessageType;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IIndustryCertification;
import com.bytedance.android.live.base.model.user.IndustryCertificationRoom;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.utils.CountDisplayUtil;
import com.bytedance.android.live.room.navi.userinfo.cert.RoomImageLayoutController;
import com.bytedance.android.live.room.navi.userinfo.model.AnchorTabType;
import com.bytedance.android.live.room.navi.userinfo.model.TabLabelType;
import com.bytedance.android.live.room.navi.userinfo_p.presenter.UserInfoTabPresenter;
import com.bytedance.android.live.room.navi.userinfo_p.viewmodel.ElementMiddleVM;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.interactivity.api.IBaseDiggService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorTabLabel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomStats;
import com.bytedance.android.livesdkapi.depend.model.live.ProfileViewData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAvator;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class UserInfoTabPresenter extends AbstractC1612000rwR {
    public final ViewGroup f;
    public final TextView g;
    public final String h;
    public View i;
    public TextView j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f6168m;
    public TextView n;
    public AbstractC1609490rsO o;
    public AbstractC1612520rxH<?> p;
    public long q;
    public long r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final int f6169t;
    public final C274780Aj3 u;
    public Disposable v;
    public int w;

    @Override // X.AbstractC1612000rwR
    public final void LJ() {
        super.LJ();
        this.r = 0L;
        this.q = 0L;
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
        this.v = null;
    }

    public static void LJIJI() {
        HashMap map = new HashMap();
        map.put("tag_order", ProfileManager.VERSION);
        map.put("tag_type", "live_wave");
        MiddlewareLiveLogger.inst().sendLog("livesdk_tag_show", map, C274780Aj3.class, IRoom.class);
    }

    public final void LJIILLIIL() {
        ElementMiddleVM elementMiddleVMNg0;
        InterfaceC1616790s4A interfaceC1616790s4A;
        InterfaceC1612480rxD interfaceC1612480rxDLIZ = C1612450rxA.LIZ();
        if (interfaceC1612480rxDLIZ != null && (elementMiddleVMNg0 = interfaceC1612480rxDLIZ.ng0()) != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) elementMiddleVMNg0.e.LIZ(elementMiddleVMNg0, ElementMiddleVM.n[3])) != null) {
            interfaceC1616790s4A.LIZ(Unit.INSTANCE);
        }
    }

    public final void LJIIL() {
        if (this.w == 5) {
            LJIJ();
            LJIIJ("flip", false);
            this.f.setVisibility(0);
            this.f.setAlpha(0.0f);
            Disposable disposableSubscribe = Observable.timer(this.f6169t, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 111), 89));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.b.add(disposableSubscribe);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0rwG] */
    public final C1611890rwG LJIIIZ() {
        final ProfileViewData profileViewData;
        Text subTitle;
        RoomAvator roomAvatorLIZJ;
        List<ProfileViewData> profileViewData2;
        Object next;
        Context context = this.f.getContext();
        if (context == null) {
            return null;
        }
        IRoom iRoomLIZIZ = LIZIZ();
        boolean z = false;
        if (iRoomLIZIZ != null && (roomAvatorLIZJ = C0AGY.LIZJ(iRoomLIZIZ)) != null && (profileViewData2 = roomAvatorLIZJ.getProfileViewData()) != null) {
            Iterator<T> it = profileViewData2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    ProfileViewData profileViewData3 = (ProfileViewData) next;
                    if (profileViewData3 != null && profileViewData3.getSource() == 2) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            profileViewData = (ProfileViewData) next;
        } else {
            profileViewData = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load widget appointment data is null: ");
        if (profileViewData == null) {
            z = true;
        }
        sb.append(z);
        C0ZOT.LIZIZ(StringBuilderCache.release(sb));
        final TextView textView = new TextView(context);
        textView.setVisibility(8);
        textView.setTextSize(1, 8.0f);
        textView.setTextColor(-1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (profileViewData != null && (subTitle = profileViewData.getSubTitle()) != null) {
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy.LIZIZ.LJ(subTitle, null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: X.0rwF
                @Override // X.InterfaceC1596470rXO
                public final void LIZ(IImageModel model) {
                    Intrinsics.checkNotNullParameter(model, "model");
                }

                @Override // X.InterfaceC1596470rXO
                public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                    Intrinsics.checkNotNullParameter(spannable, "spannable");
                    Intrinsics.checkNotNullParameter(info, "info");
                    textView.setText(spannable);
                    this.LJIILIIL(textView, spannable);
                }
            });
        }
        return new InterfaceC1611490rvc() { // from class: X.0rwG
            @Override // X.InterfaceC1611490rvc
            public final TextView LIZIZ() {
                return textView;
            }

            @Override // X.InterfaceC1611490rvc
            public final boolean LIZLLL() {
                if (profileViewData != null) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1611490rvc
            public final void LIZ() {
                C0ZOT.LIZIZ("onAppointmentHide");
                Disposable disposable = this.v;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.v = null;
            }

            @Override // X.InterfaceC1611490rvc
            public final long LJFF() {
                ProfileViewData profileViewData4 = profileViewData;
                if (profileViewData4 != null) {
                    long showDuration = profileViewData4.getShowDuration();
                    if (showDuration > 0) {
                        return showDuration;
                    }
                }
                Long value = AnonymousClass0834.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value.longValue();
            }

            @Override // X.InterfaceC1611490rvc
            public final void LJI() {
                C0ZOT.LIZIZ("onAppointmentShow");
                this.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("show_page", "live_open_top_left_anchor");
                linkedHashMap.put("is_anchor", "0");
                MiddlewareLiveLogger.inst().sendLog("livesdk_live_announce_card_show", linkedHashMap, C274780Aj3.class, Room.class);
                DataCenter dataCenterLIZ = this.LIZ();
                MiddlewareRoomContext.y8.getClass();
                MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenterLIZ);
                if (middlewareRoomContextLIZ != null) {
                    ((InterfaceC1162304Zu) middlewareRoomContextLIZ.x8.LIZ(middlewareRoomContextLIZ, MiddlewareRoomContext.z8[307])).setValue(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC1611490rvc
            public final void LIZJ(String labelType) {
                Intrinsics.checkNotNullParameter(labelType, "labelType");
                ElementMiddleVM elementMiddleVMNg0 = this.a.LIZ().ng0();
                ((InterfaceC1162304Zu) elementMiddleVMNg0.k.LIZ(elementMiddleVMNg0, ElementMiddleVM.n[9])).setValue(Boolean.valueOf(Intrinsics.areEqual(labelType, "appointment")));
            }

            @Override // X.InterfaceC1611490rvc
            public final void LJ(TextView textView2, SpannableString text) {
                Intrinsics.checkNotNullParameter(text, "text");
                if (textView2 == null) {
                    return;
                }
                this.LJIILIIL(textView2, text);
            }
        };
    }

    public final void LJIIJJI() {
        IRoom iRoomLIZIZ;
        IBaseUser owner;
        IIndustryCertification industryCertification;
        IndustryCertificationRoom room;
        C266480APr roomOwner;
        String string;
        String ownerUserIdString;
        if (this.a.isViewValid() && (iRoomLIZIZ = LIZIZ()) != null && (owner = iRoomLIZIZ.getOwner()) != null && (industryCertification = owner.getIndustryCertification()) != null && (room = industryCertification.getRoom()) != null && (roomOwner = room.getRoomOwner()) != null && roomOwner.LJ == 106) {
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if (filter instanceof IMiddlewarePageFilter) {
                String str = filter.getMap().get("enter_from_merge");
                String str2 = filter.getMap().get("enter_method");
                if (str == null) {
                    str = "";
                }
                if (str2 == null) {
                    str2 = "";
                }
                HashMap map = new HashMap();
                IRoom iRoomLIZIZ2 = LIZIZ();
                if (iRoomLIZIZ2 == null || (string = Long.valueOf(iRoomLIZIZ2.getId()).toString()) == null) {
                    string = "";
                }
                map.put("room_id", string);
                map.put("EVENT_ORIGIN_FEATUR", "TEMAI");
                map.put("enter_from_merge", str);
                map.put("enter_method", str2);
                IRoom iRoomLIZIZ3 = LIZIZ();
                if (iRoomLIZIZ3 == null || (ownerUserIdString = iRoomLIZIZ3.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "";
                }
                map.put("anchor_id", ownerUserIdString);
                map.put("_param_live_platform", "live");
                map.put("action_type", this.a.getDataCenter().get("log_action_type", ""));
                map.put("is_flagship_room", ProfileManager.VERSION);
                map.put("is_flash", "0");
                MiddlewareLiveLogger.inst().sendLog("livesdk_flagship_label_show", map, new Object[0]);
            }
        }
    }

    public final void LJIJ() {
        IRoomStats stats;
        String idStr;
        String idStr2;
        IRoomStats stats2;
        DataCenter dataCenterLIZ = LIZ();
        if (dataCenterLIZ != null) {
            dataCenterLIZ.observeForever("data_current_room_ticket_count", this);
        }
        IRoom iRoomLIZIZ = LIZIZ();
        String ownerUserIdString = null;
        lValueOf = null;
        lValueOf = null;
        lValueOf = null;
        Long lValueOf = null;
        if (iRoomLIZIZ != null) {
            stats = iRoomLIZIZ.getStats();
        } else {
            stats = null;
        }
        String str = "";
        if (stats != null) {
            try {
                DataCenter dataCenterLIZ2 = LIZ();
                if (dataCenterLIZ2 != null && dataCenterLIZ2.get("data_current_room_ticket_count") != null) {
                    DataCenter dataCenterLIZ3 = LIZ();
                    if (dataCenterLIZ3 != null) {
                        lValueOf = (Long) dataCenterLIZ3.get("data_current_room_ticket_count", (String) 0L);
                    }
                } else {
                    IRoom iRoomLIZIZ2 = LIZIZ();
                    if (iRoomLIZIZ2 != null && (stats2 = iRoomLIZIZ2.getStats()) != null) {
                        lValueOf = Long.valueOf(stats2.getTicket());
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.pre.use72", "rentic", "java/lang/Exception", ProfileManager.VERSION);
                Spm.Companion.getClass();
                Spm spmLIZ = C1614140rzt.LIZ("a100.c100.d100");
                IRoom iRoomLIZIZ3 = LIZIZ();
                String ownerUserIdString2 = lValueOf;
                if (iRoomLIZIZ3 != null) {
                    ownerUserIdString2 = iRoomLIZIZ3.getOwnerUserIdString();
                }
                spmLIZ.anchorId(String.valueOf(ownerUserIdString2));
                IRoom iRoomLIZIZ4 = LIZIZ();
                if (iRoomLIZIZ4 == null || (idStr2 = iRoomLIZIZ4.getIdStr()) == null) {
                    idStr2 = "";
                }
                spmLIZ.roomId(idStr2);
                spmLIZ.aliasAppend("render_ticket_failed");
                String message = e.getMessage();
                if (message != null) {
                    str = message;
                }
                spmLIZ.reason(str);
                spmLIZ.i();
                C1614210s00.LIZIZ(spmLIZ, this.h);
                lValueOf = 0L;
            }
            LJJ(lValueOf);
        } else {
            Spm.Companion.getClass();
            Spm spmLIZ2 = C1614140rzt.LIZ("a100.c100.d100");
            IRoom iRoomLIZIZ5 = LIZIZ();
            if (iRoomLIZIZ5 != null) {
                ownerUserIdString = iRoomLIZIZ5.getOwnerUserIdString();
            }
            spmLIZ2.anchorId(String.valueOf(ownerUserIdString));
            IRoom iRoomLIZIZ6 = LIZIZ();
            if (iRoomLIZIZ6 != null && (idStr = iRoomLIZIZ6.getIdStr()) != null) {
                str = idStr;
            }
            spmLIZ2.roomId(str);
            spmLIZ2.aliasAppend("render_ticket_failed");
            spmLIZ2.reason("room or datacenter is null");
            spmLIZ2.i();
            C1614210s00.LIZIZ(spmLIZ2, this.h);
        }
        if (LIZJ()) {
            View view = this.i;
            if (view != null) {
                view.setTag(R.id._1ep_res_0x7f0ab27d, "live_wave");
            }
            TextView textView = this.j;
            if (textView != null) {
                textView.setTag(R.id._1ep_res_0x7f0ab27d, "live_wave");
                return;
            }
            return;
        }
        TextView textView2 = this.l;
        if (textView2 == null) {
            return;
        }
        textView2.setTag(R.id._1ep_res_0x7f0ab27d, "live_wave");
    }

    public final void LJIILL(boolean z) {
        if (z) {
            LJIIJ("flip_appointment_digg", z);
        } else {
            LJIIJ("new", false);
        }
    }

    public static void LJIL(String str) {
        C1612190rwk c1612190rwkZG0;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1612480rxD interfaceC1612480rxDLIZ = C1612450rxA.LIZ();
        if (interfaceC1612480rxDLIZ != null && (c1612190rwkZG0 = interfaceC1612480rxDLIZ.zG0()) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1612190rwkZG0.c.LIZ(c1612190rwkZG0, C1612190rwk.f[1])) != null) {
            interfaceC1162304Zu.setValue(str);
        }
    }

    public final void LJJ(Long l) {
        if (l != null) {
            l.longValue();
            if (this.r > l.longValue()) {
                return;
            }
            this.r = l.longValue();
            LJIJJ(l.longValue());
        }
    }

    public final void LJII(View view) {
        IRoom iRoomLIZIZ;
        AnchorTabLabel anchorTabLabel;
        String str;
        if (view != null && (iRoomLIZIZ = LIZIZ()) != null && (anchorTabLabel = iRoomLIZIZ.getAnchorTabLabel()) != null) {
            int i = anchorTabLabel.type;
            if (i == TabLabelType.POI.value) {
                str = "poi";
            } else {
                str = "brand_flagship";
            }
            if (i == TabLabelType.QualityGeek.value) {
                view.setTag(R.id._1el_res_0x7f0ab279, "TEMAI");
            }
            view.setTag(R.id._1ep_res_0x7f0ab27d, str);
            view.setTag(R.id._1eo_res_0x7f0ab27c, Integer.valueOf(i));
            String str2 = anchorTabLabel.content;
            if (str2 == null) {
                str2 = "";
            }
            view.setTag(R.id._1em_res_0x7f0ab27a, str2);
            Map<String, String> map = anchorTabLabel.trackParams;
            if (map != null) {
                view.setTag(R.id._1eq_res_0x7f0ab27e, map);
            }
        }
    }

    @Override // X.AbstractC1612000rwR, com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        BaseLiveMessage baseLiveMessage;
        long jLongValue;
        if ((iMessage instanceof BaseLiveMessage) && (baseLiveMessage = (BaseLiveMessage) iMessage) != null) {
            IMessageType messageType = baseLiveMessage.getMessageType();
            if (messageType == MessageType.UPDATE_FAN_TICKET_MESSAGE) {
                Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.UpdateFanTicketMessage");
                C2487209i7 c2487209i7 = (C2487209i7) iMessage;
                if (!(!((ArrayList) AnchorTabType.LIZIZ).contains(Integer.valueOf(this.w))) && c2487209i7 != null && this.a.isViewValid()) {
                    if (c2487209i7.c) {
                        Long l = c2487209i7.b;
                        long jLongValue2 = 0;
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        this.r = jLongValue;
                        Long l2 = c2487209i7.b;
                        if (l2 != null) {
                            jLongValue2 = l2.longValue();
                        }
                        LJIJJ(jLongValue2);
                        return;
                    }
                    LJJ(c2487209i7.b);
                    return;
                }
                return;
            }
            if (messageType != MessageType.LIKE_MESSAGE || !C1609510rsQ.LIZ.getValue().booleanValue()) {
                return;
            }
            Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.LikeMessage");
            C259880A0h c259880A0h = (C259880A0h) iMessage;
            AbstractC1609490rsO abstractC1609490rsO = this.o;
            if (abstractC1609490rsO == null) {
                return;
            }
            abstractC1609490rsO.LJI(c259880A0h.d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIIIIZZ(java.lang.Integer r7) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.navi.userinfo_p.presenter.UserInfoTabPresenter.LJIIIIZZ(java.lang.Integer):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0rxg] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(boolean r9) {
        /*
            r8 = this;
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r8.LIZIZ()
            r4 = 0
            if (r0 == 0) goto L9f
            com.bytedance.android.livesdkapi.depend.model.live.AnchorTabLabel r7 = r0.getAnchorTabLabel()
        Lb:
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r8.LIZ()
            r0 = 0
            X.0rPs r0 = X.C1689206ch.LJFF(r0, r2)
            r6 = 0
            if (r0 == 0) goto L9d
            X.04Zy r0 = r0.getTemplateContext()
            if (r0 == 0) goto L9d
            java.lang.Object r1 = r0.getValue()
            com.bytedance.android.live.core.tetris.template.ITemplateContext r1 = (com.bytedance.android.live.core.tetris.template.ITemplateContext) r1
            if (r1 == 0) goto L9d
            java.lang.String r0 = "anchor_avatar"
            boolean r5 = r1.canTemplateElementLoad(r0)
            if (r5 == 0) goto L3e
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r8.LIZIZ()
            if (r0 == 0) goto L69
            com.bytedance.android.livesdkapi.depend.model.live.RoomAvator r0 = X.C0AGY.LIZJ(r0)
            if (r0 == 0) goto L69
            com.bytedance.android.livesdkapi.depend.model.live.AnchorTabLabel r7 = r0.getSecondTabLabel()
        L3e:
            if (r7 == 0) goto L69
            X.0rwi r3 = new X.0rwi
            r3.<init>(r8)
            android.view.ViewGroup r0 = r8.f6168m
            r8.LJII(r0)
            X.0rxg r2 = new X.0rxg
            r2.<init>()
            X.0rwp r1 = r8.a
            int r0 = r7.style
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.0rz4 r0 = r2.LIZ(r1, r0, r3)
            r8.p = r0
            if (r0 == 0) goto L62
            r0.LIZJ()
        L62:
            X.0rxH<?> r0 = r8.p
            if (r0 == 0) goto L69
            r0.LIZ(r7)
        L69:
            java.lang.String r2 = "flip_active"
            if (r5 == 0) goto La2
            if (r9 == 0) goto L75
            java.lang.String r2 = "flip_appointment_cert_digg"
            X.0rwG r4 = r8.LJIIIZ()
        L75:
            java.lang.Class<com.bytedance.android.livesdk.interactivity.api.IBaseDiggService> r0 = com.bytedance.android.livesdk.interactivity.api.IBaseDiggService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdk.interactivity.api.IBaseDiggService r1 = (com.bytedance.android.livesdk.interactivity.api.IBaseDiggService) r1
            X.0rwo r0 = new X.0rwo
            r0.<init>()
            X.0rsO r0 = r1.provideDiggCountFlipperLayoutController(r0)
            r8.o = r0
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r8.LIZ()
            if (r1 == 0) goto L9c
            X.0rsO r0 = r8.o
            if (r0 == 0) goto L95
            r0.LIZ(r1)
        L95:
            X.0rsO r0 = r8.o
            if (r0 == 0) goto L9c
            r0.LIZIZ()
        L9c:
            return
        L9d:
            r5 = 0
            goto L3e
        L9f:
            r7 = r4
            goto Lb
        La2:
            r8.LJIIJ(r2, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.navi.userinfo_p.presenter.UserInfoTabPresenter.LJIIZILJ(boolean):void");
    }

    public final void LJIJJ(long j) {
        String nickName;
        CharSequence text;
        Object text2;
        IBaseUser owner;
        String string = null;
        if (LIZJ()) {
            Object obj = "";
            if (this.w == 10) {
                this.s = CountDisplayUtil.getChineseDisplayCountDownRounding(j);
            } else {
                UIUtils.setText(this.j, CountDisplayUtil.getChineseDisplayCountDownRounding(j));
                TextView textView = this.k;
                Context context = this.a.getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f11534c, "");
                }
                UIUtils.setText(textView, string);
            }
            IRoom room = this.a.getRoom();
            if (room == null || (owner = room.getOwner()) == null || (nickName = owner.getNickName()) == null) {
                nickName = "";
            }
            TextView textView2 = this.k;
            if (textView2 == null || (text = textView2.getText()) == null) {
                text = "";
            }
            TextView textView3 = this.j;
            if (textView3 != null && (text2 = textView3.getText()) != null) {
                obj = text2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(nickName);
            sb.append((Object) text);
            sb.append(obj);
            LJIL(StringBuilderCache.release(sb));
            return;
        }
        TextView textView4 = this.l;
        if (textView4 == null) {
            return;
        }
        Context context2 = this.a.getContext();
        if (context2 != null) {
            string = context2.getString(R.string.__res_0x7f11534c, CountDisplayUtil.getChineseDisplayCountDownRounding(j));
        }
        textView4.setText(string);
    }

    public final void LJIILJJIL(Integer num) {
        String ownerUserIdString;
        String idStr;
        ArrayList arrayList;
        boolean zCanTemplateElementLoad;
        String ownerUserIdString2;
        String idStr2;
        ImageModel imageModel;
        String ownerUserIdString3;
        String idStr3;
        AnchorTabLabel anchorTabLabel;
        boolean z;
        InterfaceC1162704Zy<ITemplateContext> templateContext;
        ITemplateContext value;
        RoomAvator roomAvatorLIZJ;
        List<Long> secondLabel;
        if (num != null) {
            num.intValue();
            Spm.Companion.getClass();
            Spm spmLIZ = C1614140rzt.LIZ("a100.c100.d100");
            IRoom iRoomLIZIZ = LIZIZ();
            String str = "";
            if (iRoomLIZIZ == null || (ownerUserIdString = iRoomLIZIZ.getOwnerUserIdString()) == null) {
                ownerUserIdString = "";
            }
            spmLIZ.anchorId(ownerUserIdString);
            IRoom iRoomLIZIZ2 = LIZIZ();
            if (iRoomLIZIZ2 == null || (idStr = iRoomLIZIZ2.getIdStr()) == null) {
                idStr = "";
            }
            spmLIZ.roomId(idStr);
            spmLIZ.aliasAppend("render_anchor_tab");
            spmLIZ.addArg("type", num);
            spmLIZ.i();
            C1614210s00.LIZIZ(spmLIZ, this.h);
            this.w = num.intValue();
            String str2 = this.h;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" renderAnchorTabType  current type : ");
            sb.append(this.w);
            ALogger.d(str2, StringBuilderCache.release(sb));
            IRoom iRoomLIZIZ3 = LIZIZ();
            if (iRoomLIZIZ3 != null && (roomAvatorLIZJ = C0AGY.LIZJ(iRoomLIZIZ3)) != null && (secondLabel = roomAvatorLIZJ.getSecondLabel()) != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(secondLabel, 10));
                Iterator<T> it = secondLabel.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf((int) ((Number) it.next()).longValue()));
                }
            } else {
                arrayList = new ArrayList();
            }
            InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, LIZ());
            if (interfaceC1591810rPsLJFF != null && (templateContext = interfaceC1591810rPsLJFF.getTemplateContext()) != null && (value = templateContext.getValue()) != null) {
                zCanTemplateElementLoad = value.canTemplateElementLoad("anchor_avatar");
            } else {
                zCanTemplateElementLoad = false;
            }
            if (zCanTemplateElementLoad) {
                if (arrayList.contains(4)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList.contains(3)) {
                        LJIJ();
                        LJIIJ("flip", false);
                        return;
                    }
                    if (arrayList.contains(5)) {
                        if (C0ZOT.LIZ(LIZ())) {
                            C0ZOT.LIZIZ("appointment、cert、digg flip");
                            LJIIZILJ(true);
                            return;
                        } else {
                            C0ZOT.LIZIZ("cert、digg flip");
                            LJIIZILJ(false);
                            return;
                        }
                    }
                    if (C0ZOT.LIZ(LIZ())) {
                        C0ZOT.LIZIZ("appointment、digg flip");
                        LJIILL(true);
                        return;
                    } else {
                        C0ZOT.LIZIZ("digg flip");
                        LJIILL(false);
                        return;
                    }
                }
                if (arrayList.contains(3)) {
                    LJIJ();
                    LJIJI();
                    return;
                }
                if (arrayList.contains(0)) {
                    LJIILLIIL();
                    return;
                }
                if (arrayList.contains(5)) {
                    if (C0ZOT.LIZ(LIZ())) {
                        C0ZOT.LIZIZ("appointment、cert、digg flip");
                        LJIIZILJ(true);
                        return;
                    } else {
                        C0ZOT.LIZIZ("cert、digg flip");
                        LJIIZILJ(false);
                        return;
                    }
                }
                LJIILLIIL();
                return;
            }
            if (num.intValue() == 0) {
                return;
            }
            if (num.intValue() == 1) {
                LJIJ();
                LJIJI();
                return;
            }
            if (num.intValue() == 3) {
                LJIILL(false);
                return;
            }
            if (num.intValue() == 4) {
                LJIILLIIL();
                return;
            }
            if (num.intValue() == 5) {
                LJIJ();
                LJIIJ("flip", false);
                return;
            }
            if (num.intValue() == 8) {
                Integer value2 = C637540Osn.LIZ.getValue();
                if (value2 == null || value2.intValue() != 1) {
                    return;
                }
                if (!this.d && this.e) {
                    IRoom iRoomLIZIZ4 = LIZIZ();
                    if (iRoomLIZIZ4 != null && (anchorTabLabel = iRoomLIZIZ4.getAnchorTabLabel()) != null) {
                        imageModel = anchorTabLabel.label;
                    } else {
                        imageModel = null;
                    }
                    IRoom iRoomLIZIZ5 = LIZIZ();
                    if (iRoomLIZIZ5 != null) {
                        C266810AQy.LIZ(iRoomLIZIZ5);
                    }
                    if (imageModel == null) {
                        Spm.Companion.getClass();
                        Spm spmLIZ2 = C1614140rzt.LIZ("a100.c100.d100");
                        IRoom iRoomLIZIZ6 = LIZIZ();
                        if (iRoomLIZIZ6 == null || (ownerUserIdString3 = iRoomLIZIZ6.getOwnerUserIdString()) == null) {
                            ownerUserIdString3 = "";
                        }
                        spmLIZ2.anchorId(ownerUserIdString3);
                        IRoom iRoomLIZIZ7 = LIZIZ();
                        if (iRoomLIZIZ7 != null && (idStr3 = iRoomLIZIZ7.getIdStr()) != null) {
                            str = idStr3;
                        }
                        spmLIZ2.roomId(str);
                        spmLIZ2.aliasAppend("render_cert_failed");
                        spmLIZ2.result(-1);
                        spmLIZ2.reason("cert info is null");
                        spmLIZ2.w();
                        C1614210s00.LIZIZ(spmLIZ2, this.h);
                        return;
                    }
                    RoomImageLayoutController roomImageLayoutController = new RoomImageLayoutController(new InterfaceC1612830rxm() { // from class: X.0rwg
                        public final int LIZ;
                        public final int LIZIZ;
                        public final int LIZJ;

                        @Override // X.InterfaceC1612830rxm
                        public final ViewGroup getContainer() {
                            return this.LIZLLL.f6168m;
                        }

                        @Override // X.InterfaceC1612830rxm
                        public final void LIZ() {
                            UIUtils.setViewVisibility(this.LIZLLL.i, 8);
                            UIUtils.setViewVisibility(this.LIZLLL.n, 8);
                            UIUtils.setViewVisibility(this.LIZLLL.l, 8);
                        }

                        @Override // X.InterfaceC1612830rxm
                        public final void onUnload() {
                            UIUtils.setViewVisibility(this.LIZLLL.i, this.LIZ);
                            UIUtils.setViewVisibility(this.LIZLLL.n, this.LIZIZ);
                            UIUtils.setViewVisibility(this.LIZLLL.l, this.LIZJ);
                        }

                        @Override // X.InterfaceC1612830rxm
                        public final void onShow() {
                            IRoom iRoomLIZIZ8 = this.LIZLLL.LIZIZ();
                            if (iRoomLIZIZ8 != null && iRoomLIZIZ8.isVipRoom()) {
                                UserInfoTabPresenter userInfoTabPresenter = this.LIZLLL;
                                userInfoTabPresenter.getClass();
                                MiddlewareLiveLogger.inst().sendLog("livesdk_livevip_exclusive_live_show", userInfoTabPresenter.u, IRoom.class);
                            }
                            this.LIZLLL.LJIIJJI();
                            ViewGroup viewGroup = this.LIZLLL.f6168m;
                            if (viewGroup != null) {
                                InterfaceC1611510rve.LIZ.getClass();
                                final UserInfoTabPresenter userInfoTabPresenter2 = this.LIZLLL;
                                viewGroup.setTag(R.id._1en_res_0x7f0ab27b, new InterfaceC1611510rve() { // from class: X.0rwy
                                    @Override // X.InterfaceC1611510rve
                                    public final void onShow() {
                                        String strLIZ;
                                        IRoom iRoomLIZIZ9 = userInfoTabPresenter2.LIZIZ();
                                        if (iRoomLIZIZ9 == null || (strLIZ = C266810AQy.LIZ(iRoomLIZIZ9)) == null) {
                                            strLIZ = "";
                                        }
                                        UserInfoTabPresenter.LJIL(strLIZ);
                                    }
                                });
                            }
                        }

                        {
                            int visibility;
                            int visibility2;
                            View view = this.LIZLLL.i;
                            if (view != null) {
                                visibility = view.getVisibility();
                            } else {
                                visibility = 8;
                            }
                            this.LIZ = visibility;
                            TextView textView = this.LIZLLL.n;
                            if (textView != null) {
                                visibility2 = textView.getVisibility();
                            } else {
                                visibility2 = 8;
                            }
                            this.LIZIZ = visibility2;
                            TextView textView2 = this.LIZLLL.l;
                            this.LIZJ = textView2 != null ? textView2.getVisibility() : 8;
                        }

                        @Override // X.InterfaceC1612830rxm
                        public final void LIZIZ(Bitmap bitmap, ImageView certImg, IImageModel imageModel2) {
                            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                            Intrinsics.checkNotNullParameter(certImg, "certImg");
                            Intrinsics.checkNotNullParameter(imageModel2, "imageModel");
                            if (bitmap.getHeight() != 0) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(certImg, new FrameLayout.LayoutParams(C1621630sBy.LIZJ((int) ((bitmap.getWidth() * 10.0d) / bitmap.getHeight())), C1621630sBy.LIZJ(10)));
                            }
                        }
                    });
                    this.p = roomImageLayoutController;
                    roomImageLayoutController.LIZLLL();
                    AbstractC1612520rxH<?> abstractC1612520rxH = this.p;
                    Intrinsics.checkNotNull(abstractC1612520rxH, "null cannot be cast to non-null type com.bytedance.android.live.room.navi.userinfo.cert.RoomImageLayoutController");
                    ((RoomImageLayoutController) abstractC1612520rxH).LIZ(imageModel);
                    LJII(this.f6168m);
                    return;
                }
                Spm.Companion.getClass();
                Spm spmLIZ3 = C1614140rzt.LIZ("a100.c100.d100");
                IRoom iRoomLIZIZ8 = LIZIZ();
                if (iRoomLIZIZ8 == null || (ownerUserIdString2 = iRoomLIZIZ8.getOwnerUserIdString()) == null) {
                    ownerUserIdString2 = "";
                }
                spmLIZ3.anchorId(ownerUserIdString2);
                IRoom iRoomLIZIZ9 = LIZIZ();
                if (iRoomLIZIZ9 != null && (idStr2 = iRoomLIZIZ9.getIdStr()) != null) {
                    str = idStr2;
                }
                spmLIZ3.roomId(str);
                spmLIZ3.aliasAppend("render_cert_failed");
                spmLIZ3.result(-1);
                spmLIZ3.addArg("is_anchor", Boolean.valueOf(this.d));
                spmLIZ3.addArg("is_portrait", Boolean.valueOf(this.e));
                spmLIZ3.reason("anchor or portrait is not compliance with rules");
                spmLIZ3.w();
                C1614210s00.LIZIZ(spmLIZ3, this.h);
                return;
            }
            if (num.intValue() == 9) {
                LJIIZILJ(false);
            } else {
                LJIILLIIL();
            }
        }
    }

    public final void LJIIJ(final String str, boolean z) {
        final C1611890rwG c1611890rwGLJIIIZ;
        if (z) {
            c1611890rwGLJIIIZ = LJIIIZ();
        } else {
            c1611890rwGLJIIIZ = null;
        }
        this.o = ((IBaseDiggService) ServiceManager.LJIIJ(IBaseDiggService.class)).provideDiggCountFlipperLayoutController(new InterfaceC1609480rsN() { // from class: X.0rwj
            @Override // X.InterfaceC1609480rsN
            public final String LIZIZ() {
                return str;
            }

            @Override // X.InterfaceC1609480rsN
            public final InterfaceC1611490rvc LIZJ() {
                return c1611890rwGLJIIIZ;
            }

            @Override // X.InterfaceC1609480rsN
            public final View LJFF() {
                ViewGroup viewGroup;
                UserInfoTabPresenter userInfoTabPresenter = this.LIZ;
                if (userInfoTabPresenter.w == 11 && (viewGroup = userInfoTabPresenter.f6168m) != null) {
                    return viewGroup;
                }
                return null;
            }

            @Override // X.InterfaceC1609480rsN
            public final View LIZ() {
                TextView textView;
                if (this.LIZ.LJI() && (textView = this.LIZ.j) != null && textView.getVisibility() == 0) {
                    return this.LIZ.j;
                }
                return null;
            }

            @Override // X.InterfaceC1609480rsN
            public final View LJ() {
                TextView textView;
                if (this.LIZ.LJI() && (textView = this.LIZ.k) != null && textView.getVisibility() == 0) {
                    return this.LIZ.k;
                }
                return null;
            }

            @Override // X.InterfaceC1609480rsN
            public final View LIZLLL() {
                if (this.LIZ.LJI()) {
                    return null;
                }
                UserInfoTabPresenter userInfoTabPresenter = this.LIZ;
                if (userInfoTabPresenter.w == 9) {
                    ViewGroup viewGroup = userInfoTabPresenter.f6168m;
                    if (viewGroup == null || viewGroup.getVisibility() != 0) {
                        return null;
                    }
                    return this.LIZ.f6168m;
                }
                View view = userInfoTabPresenter.i;
                if (view != null && view.getVisibility() == 0) {
                    return this.LIZ.i;
                }
                return this.LIZ.l;
            }

            @Override // X.InterfaceC1609480rsN
            public final List<Pair<String, String>> LJI() {
                String string;
                String string2;
                UserInfoTabPresenter userInfoTabPresenter = this.LIZ;
                if (userInfoTabPresenter.w == 10) {
                    Pair[] pairArr = new Pair[2];
                    Context context = userInfoTabPresenter.a.getContext();
                    String str2 = "";
                    if (context == null || (string = context.getString(R.string.__res_0x7f11534b)) == null) {
                        string = "";
                    }
                    this.LIZ.getClass();
                    pairArr[0] = new Pair(string, "");
                    Context context2 = this.LIZ.a.getContext();
                    if (context2 == null || (string2 = context2.getString(R.string.__res_0x7f11534c)) == null) {
                        string2 = "";
                    }
                    String str3 = this.LIZ.s;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    pairArr[1] = new Pair(string2, str2);
                    return CollectionsKt__CollectionsKt.mutableListOf(pairArr);
                }
                return null;
            }

            @Override // X.InterfaceC1609480rsN
            public final void setContentDescription(String contentDescription) {
                String nickName;
                IBaseUser owner;
                Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
                IRoom room = this.LIZ.a.getRoom();
                if (room == null || (owner = room.getOwner()) == null || (nickName = owner.getNickName()) == null) {
                    nickName = "";
                }
                UserInfoTabPresenter userInfoTabPresenter = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(nickName);
                sb.append(contentDescription);
                String strRelease = StringBuilderCache.release(sb);
                userInfoTabPresenter.getClass();
                UserInfoTabPresenter.LJIL(strRelease);
            }
        });
        DataCenter dataCenterLIZ = LIZ();
        if (dataCenterLIZ != null) {
            AbstractC1609490rsO abstractC1609490rsO = this.o;
            if (abstractC1609490rsO != null) {
                abstractC1609490rsO.LIZ(dataCenterLIZ);
            }
            AbstractC1609490rsO abstractC1609490rsO2 = this.o;
            if (abstractC1609490rsO2 != null) {
                abstractC1609490rsO2.LIZIZ();
            }
        }
    }

    public final void LJIILIIL(TextView textView, SpannableString spannableString) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppointmentTextLoad, text = ");
        sb.append((Object) spannableString);
        C0ZOT.LIZIZ(StringBuilderCache.release(sb));
        if (!new SettingKey<Boolean>() { // from class: X.07zH
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            C0ZOT.LIZIZ("no change width");
            return;
        }
        if (this.v != null) {
            C0ZOT.LIZIZ("onAppointmentTextLoadSuccess appointmentHideAction != null");
            return;
        }
        TextPaint paint = textView.getPaint();
        int iMeasureText = 0;
        if (paint != null) {
            iMeasureText = (int) paint.measureText(spannableString, 0, spannableString.length());
        }
        final int iIntValue = this.a.LIZ().ng0().bl1().getValue().intValue();
        final int iIntValue2 = this.a.LIZ().ng0().al1().getValue().intValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("textLength = ");
        sb2.append(iMeasureText);
        sb2.append(", oldMiddleMaxWidth = ");
        sb2.append(iIntValue);
        sb2.append(", oldMiddleWidth = ");
        sb2.append(iIntValue2);
        C0ZOT.LIZIZ(StringBuilderCache.release(sb2));
        if (iMeasureText > iIntValue2) {
            C0ZOT.LIZIZ("change middle width");
            this.a.LIZ().ng0().bl1().setValue(Integer.valueOf(iMeasureText));
            this.a.LIZ().ng0().al1().setValue(Integer.valueOf(iMeasureText));
            this.v = Disposables.INSTANCE.fromAction(new Function0<Unit>() { // from class: com.bytedance.android.live.room.navi.userinfo_p.presenter.UserInfoTabPresenter$onAppointmentTextLoadSuccess$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("reset middle width, oldMiddleMaxWidth = ");
                    sb3.append(iIntValue);
                    sb3.append(", oldMiddleWidth = ");
                    sb3.append(iIntValue2);
                    C0ZOT.LIZIZ(StringBuilderCache.release(sb3));
                    this.a.LIZ().ng0().bl1().setValue(Integer.valueOf(iIntValue));
                    this.a.LIZ().ng0().al1().setValue(Integer.valueOf(iIntValue2));
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        this.v = Disposables.INSTANCE.fromAction(AFLambdaS330S0000000_32.get$arr$(46));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoTabPresenter(InterfaceC1612240rwp userInfoAbility, ViewGroup mUserNameLayout, TextView mNameAreaTempAnimSubTitleView) {
        super(userInfoAbility);
        Intrinsics.checkNotNullParameter(userInfoAbility, "userInfoAbility");
        Intrinsics.checkNotNullParameter(mUserNameLayout, "mUserNameLayout");
        Intrinsics.checkNotNullParameter(mNameAreaTempAnimSubTitleView, "mNameAreaTempAnimSubTitleView");
        this.f = mUserNameLayout;
        this.g = mNameAreaTempAnimSubTitleView;
        this.h = "UserInfoMiddlePresenter";
        this.f6169t = LivePhotoEditExperiments.DEFAULT;
        this.u = new C274780Aj3();
    }

    public final Disposable LJIJJLI(int i, long j, String str) {
        View viewLIZLLL;
        AbstractC1609490rsO abstractC1609490rsO;
        TextView textView = this.g;
        if (textView == null) {
            return null;
        }
        textView.setText(str);
        textView.setTextColor(i);
        if (this.d) {
            textView.setTextSize(10.0f);
        } else {
            textView.setTextSize(8.0f);
        }
        AbstractC1609490rsO abstractC1609490rsO2 = this.o;
        if (abstractC1609490rsO2 == null || abstractC1609490rsO2.LIZLLL() == null ? !((viewLIZLLL = this.i) != null || (viewLIZLLL = this.l) != null) : !((abstractC1609490rsO = this.o) != null && (viewLIZLLL = abstractC1609490rsO.LIZLLL()) != null)) {
            return null;
        }
        return C07WN.LIZ(textView, viewLIZLLL, new ALambdaS969S0100000_32(this, 8), j);
    }
}
