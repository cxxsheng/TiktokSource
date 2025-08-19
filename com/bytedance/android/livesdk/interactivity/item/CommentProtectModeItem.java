package com.bytedance.android.livesdk.interactivity.item;

import X.AbstractViewOnClickListenerC1594540rUH;
import X.C04YG;
import X.C06R7;
import X.C0BVX;
import X.C1214250hau;
import X.C1408700meX;
import X.C1578470r4M;
import X.C1585930rGO;
import X.C1585940rGP;
import X.C2359291HGy;
import X.C261880A7z;
import X.InterfaceC1162204Zt;
import X.InterfaceC1621510sBm;
import X.InterfaceC1702306eo;
import Y.ACListenerS5S0300000_3;
import Y.AConsumerS119S0100000_32;
import Y.AObserverS262S0100000_32;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.interactivity.PSOperatePanelDialog;
import com.bytedance.android.livesdk.interactivity.api.commentcontrol.api.CommentControlRetrofitApi;
import com.bytedance.android.livesdk.interactivity.api.commentcontrol.model.GetCommentControlMessageResponse;
import com.bytedance.android.livesdk.interactivity.api.commentcontrol.utils.CommentControlSwitchHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.enums.PanelItemSymbol;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public final class CommentProtectModeItem extends C0BVX {
    public final RoomContext LJ;
    public ImageView LJFF;
    public ImageView LJI;
    public LiveSwitchButton LJII;
    public TextView LJIIIIZZ;
    public ImageView LJIIIZ;
    public LiveSwitchButton LJIIJ;
    public TextView LJIIJJI;
    public TextView LJIIL;
    public TextView LJIILIIL;
    public TextView LJIILJJIL;

    @Override // X.C0BVX, X.InterfaceC300900Bk5
    public final void onDestroyView() {
        this.LIZIZ = null;
    }

    @Override // X.C0BVX
    public final int LJ() {
        long jLIZJ = CommentControlSwitchHelper.LIZJ();
        PluginProperty<Long> pluginProperty = CommentControlSwitchHelper.LIZ;
        if (jLIZJ == 0 || jLIZJ != 1) {
            return R.layout.__res_0x7f0d4079;
        }
        return R.layout.__res_0x7f0d407a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            r8 = this;
            java.lang.String r1 = r8.LIZLLL()
            java.lang.String r0 = "event_user_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            java.util.Map r7 = kotlin.collections.MapsKt.mapOf(r0)
            com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.enums.PanelItemSymbol r0 = r8.LIZ
            long r2 = r0.getId()
            X.04YG r6 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r4 = 0
            r1 = 3
            r0 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r6, r0, r4, r1)
            if (r0 == 0) goto L37
            X.06eo r0 = r0.isAnchor()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            r0 = 1
            if (r1 != r0) goto L37
        L33:
            X.C0BVZ.LIZ(r0, r2, r7)
            return
        L37:
            r0 = 0
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.item.CommentProtectModeItem.LJFF():void");
    }

    @Override // X.C0BVX, X.InterfaceC300900Bk5
    public final void onClick(View view) {
        CommentControlSwitchHelper.LJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentProtectModeItem(RoomContext roomContext) {
        super(PanelItemSymbol.COMMENT_CONTROL_MODE);
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.LJ = roomContext;
    }

    public final void LJII(TextView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        CommentControlSwitchHelper.LJ();
        AbstractViewOnClickListenerC1594540rUH abstractViewOnClickListenerC1594540rUH = new AbstractViewOnClickListenerC1594540rUH() { // from class: X.0rI2
            @Override // X.AbstractViewOnClickListenerC1594540rUH
            public final void LIZIZ(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                ALogger.d("CommentProtectModeItem", "processSpanClic onViewClick");
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
            @Override // X.AbstractViewOnClickListenerC1594540rUH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(android.view.View r5, X.InterfaceC1586960rI3 r6, android.text.style.ClickableSpan r7) {
                /*
                    r4 = this;
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "action"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "span"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    boolean r0 = r6 instanceof X.C1587950rJe
                    if (r0 == 0) goto L67
                    X.0rJe r6 = (X.C1587950rJe) r6
                    if (r6 == 0) goto L67
                    X.0r8g r3 = r6.LIZ
                    boolean r0 = r3 instanceof X.InterfaceC1586860rHt
                    if (r0 == 0) goto L67
                    X.0rHt r3 = (X.InterfaceC1586860rHt) r3
                    if (r3 == 0) goto L67
                    com.bytedance.android.live.base.model.message.SchemaInfo r2 = r3.LIZIZ()
                    java.lang.String r0 = r2.getSchemaUrl()
                    if (r0 == 0) goto L37
                    java.lang.String r1 = r2.getSchemaUrl()
                    java.lang.String r0 = ""
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L5d
                L37:
                    java.lang.String r1 = r2.a
                    if (r1 == 0) goto L5d
                    java.lang.String r0 = "live_manager_scheme_to_shield_words"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L4b
                    java.lang.String r0 = "live_manager_scheme_to_mute"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L5d
                L4b:
                    X.06vF r0 = X.C1804206vF.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.String r0 = (java.lang.String) r0
                    r2.setSchemaUrl(r0)
                    java.lang.String r1 = "CommentProtectModeItem"
                    java.lang.String r0 = "processSpanClick use local settings url"
                    com.bytedance.android.live.core.log.ALogger.d(r1, r0)
                L5d:
                    boolean r1 = X.C1590930rOS.LIZ(r3)
                L61:
                    com.bytedance.android.livesdk.interactivity.item.CommentProtectModeItem r0 = r4.a
                    r0.LJFF()
                    return r1
                L67:
                    r1 = 0
                    goto L61
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1586950rI2.LIZ(android.view.View, X.0rI3, android.text.style.ClickableSpan):boolean");
            }
        };
        view.setMovementMethod(C1214250hau.LIZ());
        view.setHighlightColor(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, abstractViewOnClickListenerC1594540rUH);
    }

    @Override // X.InterfaceC300900Bk5
    public final boolean LIZJ(C1578470r4M event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        C261880A7z c261880A7z = CommentControlSwitchHelper.LJ;
        if (c261880A7z == null) {
            c261880A7z = new C261880A7z();
        }
        if (c261880A7z.d == 1) {
            z = true;
        } else {
            z = false;
        }
        if (this.LJ.isAnchor().getValue().booleanValue() && z && C1408700meX.LIZ.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public final void LJI(boolean z) {
        boolean z2;
        Object obj;
        Object obj2;
        Object obj3;
        String idStr;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        Map extra = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event_user_type", LIZLLL()));
        long id = this.LIZ.getId();
        Intrinsics.checkNotNullParameter(extra, "extra");
        HashMap map = new HashMap();
        map.putAll(extra);
        map.put("item_id", String.valueOf(id));
        C04YG c04yg = RoomContext.R9;
        String ownerUserIdString = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_anchor", obj);
        if (z) {
            obj2 = "0";
        } else if (!z) {
            obj2 = ProfileManager.VERSION;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        map.put("before_status", obj2);
        if (!z) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        map.put("after_status", obj3);
        if (id == PanelItemSymbol.COMMENT_CONTROL_MODE.getId()) {
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (room2 = roomContextLIZLLL2.getRoom()) != null && (value2 = room2.getValue()) != null) {
                idStr = value2.getIdStr();
            } else {
                idStr = null;
            }
            map.put("anchor_id", idStr);
            RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL3 != null && (room = roomContextLIZLLL3.getRoom()) != null && (value = room.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            }
            map.put("room_id", ownerUserIdString);
            long jLIZJ = CommentControlSwitchHelper.LIZJ();
            if (jLIZJ == 0 || jLIZJ != 1) {
                str = "0";
            }
            map.put("item_style", str);
        }
        C2359291HGy.LIZLLL().sendLog("live_public_screen_action_sheet_item_slide", map, Room.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, java.lang.Object, java.lang.String] */
    @Override // X.C0BVX, X.InterfaceC300900Bk5
    public final void LIZIZ(C1578470r4M event, C06R7 bridge) {
        ImageView imageView;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        ViewModelStoreOwner viewModelStoreOwner;
        LifecycleOwner viewLifecycleOwner;
        Fragment fragment;
        ImageView imageView2;
        TextView textView5;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        TextView textView6;
        ViewModelStoreOwner viewModelStoreOwner2;
        LifecycleOwner viewLifecycleOwner2;
        Fragment fragment2;
        ImageView imageView6;
        TextView textView7;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        super.LIZIZ(event, bridge);
        PluginProperty<Long> pluginProperty = CommentControlSwitchHelper.LIZ;
        CommentControlSwitchHelper.LIZ(this.LJ.getRoom().getValue().getId());
        long jLIZJ = CommentControlSwitchHelper.LIZJ();
        LiveSwitchButton liveSwitchButton = null;
        if (jLIZJ == 0) {
            View view = getView(event.LIZIZ);
            if (view != null && (textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3cy_res_0x7f0abece)) != null) {
                textView7.setText(R.string.__res_0x7f11ac52);
            }
            View view2 = getView(event.LIZIZ);
            if (view2 != null) {
                imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.nnc);
            } else {
                imageView3 = null;
            }
            this.LJFF = imageView3;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C261880A7z c261880A7z = CommentControlSwitchHelper.LJ;
            if (c261880A7z == null) {
                c261880A7z = new C261880A7z();
            }
            ?? r2 = c261880A7z.e;
            objectRef.element = r2;
            if (Intrinsics.areEqual((Object) r2, "")) {
                ImageView imageView7 = this.LJFF;
                if (imageView7 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(imageView7);
                }
            } else if (r2 == 0) {
                ImageView imageView8 = this.LJFF;
                if (imageView8 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(imageView8);
                }
            } else {
                ImageView imageView9 = this.LJFF;
                if (imageView9 != null) {
                    UtilityKotlinExtentionsKt.LJIL(imageView9);
                }
                if (objectRef.element != 0 && (imageView4 = this.LJFF) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS5S0300000_3(event, objectRef, this, 8));
                }
            }
            View view3 = getView(event.LIZIZ);
            if (view3 != null) {
                imageView5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.red_dot);
            } else {
                imageView5 = null;
            }
            this.LJI = imageView5;
            Long lLIZLLL = CommentControlSwitchHelper.LIZLLL();
            if (lLIZLLL != null) {
                if (lLIZLLL.longValue() == 0) {
                    ImageView imageView10 = this.LJI;
                    if (imageView10 != null) {
                        UtilityKotlinExtentionsKt.LJIL(imageView10);
                    }
                } else if (lLIZLLL.longValue() == 1 && (imageView6 = this.LJI) != null) {
                    UtilityKotlinExtentionsKt.LJIJI(imageView6);
                }
            }
            View view4 = getView(event.LIZIZ);
            if (view4 != null) {
                textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._3cu_res_0x7f0abeca);
            } else {
                textView6 = null;
            }
            this.LJIIIIZZ = textView6;
            Object obj = event.LIZIZ;
            if (obj instanceof ViewModelStoreOwner) {
                viewModelStoreOwner2 = (ViewModelStoreOwner) obj;
            } else {
                viewModelStoreOwner2 = null;
            }
            if ((bridge instanceof PSOperatePanelDialog) && (fragment2 = (Fragment) bridge) != null) {
                viewLifecycleOwner2 = fragment2.getViewLifecycleOwner();
            } else {
                viewLifecycleOwner2 = null;
            }
            if (viewModelStoreOwner2 != null) {
                C1585940rGP c1585940rGP = (C1585940rGP) new ViewModelProvider(viewModelStoreOwner2).get(C1585940rGP.class);
                CommentControlSwitchHelper.LIZJ = c1585940rGP;
                MutableLiveData<GetCommentControlMessageResponse> mutableLiveData = c1585940rGP.a;
                Intrinsics.checkNotNull(viewLifecycleOwner2);
                mutableLiveData.observe(viewLifecycleOwner2, new AObserverS262S0100000_32(this, 1));
            } else {
                ALogger.e("CommentProtectModeItem", "viewModelStoreOwner is null");
            }
            View view5 = getView(event.LIZIZ);
            if (view5 != null) {
                liveSwitchButton = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.xy3);
            }
            this.LJII = liveSwitchButton;
            C261880A7z c261880A7z2 = CommentControlSwitchHelper.LJ;
            if (c261880A7z2 == null) {
                c261880A7z2 = new C261880A7z();
            }
            if (c261880A7z2.b == 1) {
                LiveSwitchButton liveSwitchButton2 = this.LJII;
                if (liveSwitchButton2 != null) {
                    liveSwitchButton2.setChecked(true);
                }
            } else {
                LiveSwitchButton liveSwitchButton3 = this.LJII;
                if (liveSwitchButton3 != null) {
                    liveSwitchButton3.setChecked(false);
                }
            }
            LiveSwitchButton liveSwitchButton4 = this.LJII;
            if (liveSwitchButton4 != null) {
                liveSwitchButton4.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: com.bytedance.android.livesdk.interactivity.item.CommentProtectModeItem$onShow$3
                    @Override // X.InterfaceC1621510sBm
                    public final void onCheckedChanged(LiveSwitchButton liveSwitchButton5, boolean z) {
                        long j;
                        CommentControlSwitchHelper.LJ();
                        this.a.LJI(z);
                        CommentControlRetrofitApi commentControlRetrofitApi = (CommentControlRetrofitApi) LiveClient.get().getService(CommentControlRetrofitApi.class);
                        long id = this.a.LJ.getRoom().getValue().getId();
                        long jLIZJ2 = CommentControlSwitchHelper.LIZJ();
                        if (z) {
                            j = 1;
                        } else {
                            j = 0;
                        }
                        commentControlRetrofitApi.updateCommentControlStatusRequest(id, jLIZJ2, j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this.a, 750), 348), new AConsumerS119S0100000_32((Function1) AFLambdaS356S0000000_4.get$arr$(90), 348));
                        this.a.LJFF();
                    }
                });
                return;
            }
            return;
        }
        if (jLIZJ != 1) {
            return;
        }
        View view6 = getView(event.LIZIZ);
        if (view6 != null && (textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._3cy_res_0x7f0abece)) != null) {
            textView5.setText(R.string.__res_0x7f11ac52);
        }
        View view7 = getView(event.LIZIZ);
        if (view7 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.red_dot);
        } else {
            imageView = null;
        }
        this.LJIIIZ = imageView;
        Long lLIZLLL2 = CommentControlSwitchHelper.LIZLLL();
        if (lLIZLLL2 != null) {
            if (lLIZLLL2.longValue() == 0) {
                ImageView imageView11 = this.LJIIIZ;
                if (imageView11 != null) {
                    UtilityKotlinExtentionsKt.LJIL(imageView11);
                }
            } else if (lLIZLLL2.longValue() == 1 && (imageView2 = this.LJIIIZ) != null) {
                UtilityKotlinExtentionsKt.LJIJI(imageView2);
            }
        }
        View view8 = getView(event.LIZIZ);
        if (view8 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._2jj_res_0x7f0ab98b);
        } else {
            textView = null;
        }
        this.LJIIJJI = textView;
        View view9 = getView(event.LIZIZ);
        if (view9 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id._2jk_res_0x7f0ab98c);
        } else {
            textView2 = null;
        }
        this.LJIIL = textView2;
        View view10 = getView(event.LIZIZ);
        if (view10 != null) {
            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id._2jl_res_0x7f0ab98d);
        } else {
            textView3 = null;
        }
        this.LJIILIIL = textView3;
        View view11 = getView(event.LIZIZ);
        if (view11 != null) {
            textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id._3cu_res_0x7f0abeca);
        } else {
            textView4 = null;
        }
        this.LJIILJJIL = textView4;
        Object obj2 = event.LIZIZ;
        if (obj2 instanceof ViewModelStoreOwner) {
            viewModelStoreOwner = (ViewModelStoreOwner) obj2;
        } else {
            viewModelStoreOwner = null;
        }
        if ((bridge instanceof PSOperatePanelDialog) && (fragment = (Fragment) bridge) != null) {
            viewLifecycleOwner = fragment.getViewLifecycleOwner();
        } else {
            viewLifecycleOwner = null;
        }
        if (viewModelStoreOwner != null) {
            C1585930rGO c1585930rGO = (C1585930rGO) new ViewModelProvider(viewModelStoreOwner).get(C1585930rGO.class);
            CommentControlSwitchHelper.LIZLLL = c1585930rGO;
            MutableLiveData<GetCommentControlMessageResponse> mutableLiveData2 = c1585930rGO.a;
            Intrinsics.checkNotNull(viewLifecycleOwner);
            mutableLiveData2.observe(viewLifecycleOwner, new AObserverS262S0100000_32(this, 2));
        } else {
            ALogger.e("CommentProtectModeItem", "viewModelStoreOwner is null");
        }
        View view12 = getView(event.LIZIZ);
        if (view12 != null) {
            liveSwitchButton = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.xy3);
        }
        this.LJIIJ = liveSwitchButton;
        C261880A7z c261880A7z3 = CommentControlSwitchHelper.LJ;
        if (c261880A7z3 == null) {
            c261880A7z3 = new C261880A7z();
        }
        if (c261880A7z3.b == 1) {
            LiveSwitchButton liveSwitchButton5 = this.LJIIJ;
            if (liveSwitchButton5 != null) {
                liveSwitchButton5.setChecked(true);
            }
        } else {
            LiveSwitchButton liveSwitchButton6 = this.LJIIJ;
            if (liveSwitchButton6 != null) {
                liveSwitchButton6.setChecked(false);
            }
        }
        LiveSwitchButton liveSwitchButton7 = this.LJIIJ;
        if (liveSwitchButton7 == null) {
            return;
        }
        liveSwitchButton7.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: com.bytedance.android.livesdk.interactivity.item.CommentProtectModeItem$onShow$5
            @Override // X.InterfaceC1621510sBm
            public final void onCheckedChanged(LiveSwitchButton liveSwitchButton8, boolean z) {
                long j;
                CommentControlSwitchHelper.LJ();
                this.a.LJI(z);
                CommentControlRetrofitApi commentControlRetrofitApi = (CommentControlRetrofitApi) LiveClient.get().getService(CommentControlRetrofitApi.class);
                long id = this.a.LJ.getRoom().getValue().getId();
                long jLIZJ2 = CommentControlSwitchHelper.LIZJ();
                if (z) {
                    j = 1;
                } else {
                    j = 0;
                }
                commentControlRetrofitApi.updateCommentControlStatusRequest(id, jLIZJ2, j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this.a, 751), 348), new AConsumerS119S0100000_32((Function1) AFLambdaS356S0000000_4.get$arr$(91), 348));
                this.a.LJFF();
            }
        });
    }
}
