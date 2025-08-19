package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS67S0100000_30;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.vip.Emoji;
import com.bytedance.android.live.profit.vip.IEmojiLabel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.event.ISendCommentEvent;
import com.bytedance.android.livesdk.event.SendSubscribeEmojiEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r9K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581550r9K extends RelativeLayout implements C08PA {
    public final String a;
    public RelativeLayout b;
    public TextView c;
    public Button d;
    public RecyclerView e;
    public C849740XEz f;
    public InterfaceC1581650r9U g;
    public final CompositeDisposable h;
    public int i;
    public boolean j;
    public boolean k;
    public C0AY7 l;

    /* renamed from: m, reason: collision with root package name */
    public int f3454m;

    public final String getMessageSource() {
        return this.a;
    }

    private final RecyclerView.ItemDecoration getItemDecoration() {
        return new RecyclerView.ItemDecoration() { // from class: X.0rCn
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                C1581550r9K c1581550r9K = this.a;
                if (c1581550r9K.j && childAdapterPosition < c1581550r9K.i) {
                    outRect.top = C1621630sBy.LIZJ(17.0f);
                }
                outRect.left = this.a.getHorSpaceOffset() * (childAdapterPosition % this.a.i);
                outRect.right = 0;
                outRect.bottom = C1621630sBy.LIZJ(8.0f);
            }
        };
    }

    public final int getHorSpaceOffset() {
        if (this.f3454m == -1) {
            int iLJJI = (C1621630sBy.LJJI() - C1621630sBy.LIZJ(32.0f)) - (this.i * C1621630sBy.LIZJ(80.0f));
            int i = this.i;
            this.f3454m = iLJJI / (i * (i - 1));
        }
        return this.f3454m;
    }

    public final void setOnSubscribeEmojiSendListener(InterfaceC1581650r9U listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.ui.sub.SubscribeSelectPanel", "com_bytedance_android_livesdk_widget_ui_subscribe_SubscribeSelectPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C08PA
    public final void LIZ(Emoji emoji) {
        String str;
        Object objLJ;
        int i;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCZ0;
        if (emoji != null && this.g != null) {
            InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
            if (interfaceC1635730sYiLJIIIIZZ != null && (interfaceC1162204ZtCZ0 = interfaceC1635730sYiLJIIIIZZ.CZ0()) != null && interfaceC1162204ZtCZ0.getValue().booleanValue()) {
                ToastUtil.centerToast(R.string.__res_0x7f11b06a);
                return;
            }
            if (!this.j) {
                if (this.k) {
                    i = R.string.__res_0x7f119627;
                } else {
                    i = R.string.__res_0x7f11b06b;
                }
                ToastUtil.centerToast(i);
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (emoji.getLabel() != null) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_exclusive_emoji", str);
            HashMap map = new HashMap();
            String str2 = this.a;
            if (str2 != null) {
                map.put("message_source", str2);
            }
            RxBus rxBusLIZJ = RxBus.LIZJ();
            long id = emoji.getId();
            int emojiScaleType = (int) emoji.getEmojiScaleType();
            boolean zIsNew = emoji.isNew();
            ISendCommentEvent.Sender sender = ISendCommentEvent.Sender.CommentWidget;
            InterfaceC1581650r9U interfaceC1581650r9U = this.g;
            if (interfaceC1581650r9U != null) {
                objLJ = interfaceC1581650r9U.LJ();
            } else {
                objLJ = null;
            }
            rxBusLIZJ.LIZ(new SendSubscribeEmojiEvent(id, 3, emojiScaleType, zIsNew, sender, linkedHashMap, objLJ, map));
            InterfaceC1581650r9U interfaceC1581650r9U2 = this.g;
            if (interfaceC1581650r9U2 == null) {
                return;
            }
            interfaceC1581650r9U2.dismissDialog();
        }
    }

    public final void setItemsData(C1584160rDX c1584160rDX) {
        boolean z;
        int i;
        String str;
        String str2;
        if (c1584160rDX == null) {
            return;
        }
        int i2 = 0;
        if (c1584160rDX.LIZIZ != 2) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
        C0AY7 c0ay7 = c1584160rDX.LJI;
        this.l = c0ay7;
        this.k = c1584160rDX.LJII;
        C849740XEz c849740XEz = null;
        if (c0ay7 != null && (str2 = c0ay7.a) != null) {
            TextView textView = this.c;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("notMemberTextView");
                textView = null;
            }
            textView.setText(str2);
        }
        C0AY7 c0ay72 = this.l;
        if (c0ay72 != null && (str = c0ay72.c) != null) {
            Button button = this.d;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jumpToSubscribeBtn");
                button = null;
            }
            button.setText(str);
        }
        C0AY7 c0ay73 = this.l;
        if (c0ay73 != null) {
            boolean z2 = c0ay73.b;
            Button button2 = this.d;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jumpToSubscribeBtn");
                button2 = null;
            }
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            button2.setVisibility(i);
        }
        RelativeLayout relativeLayout = this.b;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("notMemberView");
            relativeLayout = null;
        }
        if (this.j) {
            i2 = 8;
        }
        relativeLayout.setVisibility(i2);
        C849740XEz c849740XEz2 = this.f;
        if (c849740XEz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiAdapter");
            c849740XEz2 = null;
        }
        c849740XEz2.setItems(c1584160rDX.LIZ);
        C849740XEz c849740XEz3 = this.f;
        if (c849740XEz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiAdapter");
        } else {
            c849740XEz = c849740XEz3;
        }
        c849740XEz.notifyDataSetChanged();
    }

    public final void LIZIZ(boolean z) {
        int i;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCZ0;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        Observable<? extends C1584160rDX> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        C1584160rDX value;
        if (z) {
            i = 4;
        } else {
            i = 8;
        }
        this.i = i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ze3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ze5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ze4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        Button button = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.d = button;
        C849740XEz c849740XEz = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jumpToSubscribeBtn");
            button = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS67S0100000_30(this, 57));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zeq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        C849740XEz c849740XEz2 = new C849740XEz();
        c849740XEz2.LLLLJI(Emoji.class, new C0XF0<Emoji, C08UP>(this) { // from class: X.0r9J
            public final C08PA b;

            {
                Intrinsics.checkNotNullParameter(this, "clickListener");
                this.b = this;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cfa, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C08UP(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Emoji emoji) {
                IEmojiLabel label;
                IEmojiLabel label2;
                IImageModel img;
                InterfaceC1604770rkm interfaceC1604770rkm;
                InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCZ02;
                C08UP holder = (C08UP) viewHolder;
                Emoji item = emoji;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                ImageLoader.LJFF(holder.a, item.getImg());
                if (item.isLock() || ((interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ()) != null && (interfaceC1162204ZtCZ02 = interfaceC1635730sYiLJIIIIZZ.CZ0()) != null && interfaceC1162204ZtCZ02.getValue().booleanValue())) {
                    holder.a.setAlpha(0.5f);
                    holder.b.setVisibility(0);
                } else {
                    holder.a.setAlpha(1.0f);
                    holder.b.setVisibility(8);
                }
                if (item.getLabel() != null && (label2 = item.getLabel()) != null && label2.getImg() != null) {
                    final ImageView imageView = holder.d;
                    IEmojiLabel label3 = item.getLabel();
                    if (label3 != null && (img = label3.getImg()) != null && (interfaceC1604770rkm = (InterfaceC1604770rkm) ServiceManager.getService(InterfaceC1604770rkm.class)) != null) {
                        interfaceC1604770rkm.LJJLIIIJL(img, new InterfaceC915670ZpK() { // from class: X.0703
                            @Override // X.InterfaceC915670ZpK
                            public final void LIZ(Bitmap bitmap) {
                                Bitmap bitmapCopy;
                                if (bitmap != null && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null) {
                                    ImageView imageView2 = imageView;
                                    imageView2.setImageDrawable(new BitmapDrawable(imageView2.getResources(), bitmapCopy));
                                }
                            }
                        });
                    }
                    holder.d.setVisibility(0);
                    holder.c.setVisibility(8);
                } else if ((item.getLabel() != null && (label = item.getLabel()) != null && label.getImg() != null) || !item.isNew()) {
                    holder.c.setVisibility(8);
                    holder.d.setVisibility(8);
                } else {
                    holder.c.setVisibility(0);
                    holder.d.setVisibility(8);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS18S0200000_4(holder, item, 375));
                holder.e = this.b;
            }
        });
        this.f = c849740XEz2;
        RecyclerView recyclerView = this.e;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        C849740XEz c849740XEz3 = this.f;
        if (c849740XEz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiAdapter");
            c849740XEz3 = null;
        }
        recyclerView.setAdapter(c849740XEz3);
        recyclerView.setLayoutManager(new SSGridLayoutManager(recyclerView.getContext(), this.i, 1));
        recyclerView.addItemDecoration(getItemDecoration());
        recyclerView.setHasFixedSize(true);
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI != null) {
            InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ0 = interfaceC1576830r1iLJIIJJI.sQ0();
            if (interfaceC1162204ZtSQ0 != null && (value = interfaceC1162204ZtSQ0.getValue()) != null) {
                C849740XEz c849740XEz4 = this.f;
                if (c849740XEz4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiAdapter");
                } else {
                    c849740XEz = c849740XEz4;
                }
                if (c849740XEz.a.isEmpty() && (!value.LIZ.isEmpty())) {
                    setItemsData(value);
                }
            }
            InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ02 = interfaceC1576830r1iLJIIJJI.sQ0();
            if (interfaceC1162204ZtSQ02 != null && (observableOnValueChanged2 = interfaceC1162204ZtSQ02.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 980), 431))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.h);
            }
        }
        if (interfaceC1635730sYiLJIIIIZZ != null && (interfaceC1162204ZtCZ0 = interfaceC1635730sYiLJIIIIZZ.CZ0()) != null && (observableOnValueChanged = interfaceC1162204ZtCZ0.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 981), 431))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1581550r9K(Context context, String str) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = str;
        this.h = new CompositeDisposable();
        this.i = 4;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d42e3, this);
        this.f3454m = -1;
    }
}
