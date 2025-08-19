package com.bytedance.android.livesdk.interactivity.comment.newinput.provider;

import X.AbstractC1581920r9v;
import X.AbstractC1582200rAN;
import X.C1414530mnw;
import X.C1575360qzL;
import X.C1575450qzU;
import X.C1576120r0Z;
import X.C1578090r3k;
import X.C1581930r9w;
import X.C1581950r9y;
import X.C1581960r9z;
import X.C1581980rA1;
import X.C1621630sBy;
import X.C1635900sYz;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1575530qzc;
import X.InterfaceC1576960r1v;
import X.InterfaceC1582240rAR;
import X.InterfaceC1582650rB6;
import X.InterfaceC1635730sYi;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.GradientEditText;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.privilege.model.danmu.ITabItem;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider;
import com.bytedance.android.livesdk.interactivity.comment.view.BarrageView;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS18S0410000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class ContentSectionProvider implements InterfaceC1582650rB6<ContentSectionController, InterfaceC1582240rAR> {
    public static final C1581980rA1 LJI = new InterfaceC1582240rAR() { // from class: X.0rA1
        @Override // X.InterfaceC1582240rAR
        public final void LIZJ() {
        }

        @Override // X.InterfaceC1582240rAR
        public final int LJ() {
            return 0;
        }

        @Override // X.InterfaceC1582240rAR
        public final void LJFF(FusionEmoji emoji) {
            Intrinsics.checkNotNullParameter(emoji, "emoji");
        }

        @Override // X.InterfaceC1582240rAR
        public final void LJIIJ(TextWatcher watcher) {
            Intrinsics.checkNotNullParameter(watcher, "watcher");
        }

        @Override // X.InterfaceC1582240rAR
        public final void LJIIJJI(ITabItem tabItem) {
            Intrinsics.checkNotNullParameter(tabItem, "tabItem");
        }

        @Override // X.InterfaceC1582240rAR
        public final void LJIIL(IActivityEmoji activityEmoji) {
            Intrinsics.checkNotNullParameter(activityEmoji, "activityEmoji");
        }

        @Override // X.InterfaceC1582240rAR
        public final void LJIJI(FusionEmoji emoji) {
            Intrinsics.checkNotNullParameter(emoji, "emoji");
        }

        @Override // X.InterfaceC1582240rAR
        public final long LJIJJ() {
            return 0L;
        }

        @Override // X.InterfaceC1582240rAR
        public final void stopLoading() {
        }

        @Override // X.InterfaceC1582240rAR
        public final int[] LJIILIIL() {
            return new int[]{0, 0};
        }
    };
    public AbstractC1582200rAN LIZ;
    public final InputSectionType LIZIZ = InputSectionType.CONTENT;
    public final CompositeDisposable LIZJ = new CompositeDisposable();
    public final int LIZLLL;
    public ContentSectionController LJ;
    public final C1581960r9z LJFF;

    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return this.LJ;
    }

    public final class ContentSectionController extends AbstractC1581920r9v {
        public HSImageView c;
        public BarrageView d;
        public FrameLayout e;
        public GradientEditText f;
        public TextView g;
        public long h;
        public final InterfaceC1635730sYi i;
        public boolean j;
        public final float k;
        public final CopyOnWriteArrayList<TextWatcher> l;

        /* renamed from: m, reason: collision with root package name */
        public int f6611m;
        public int n;
        public final C1581950r9y o;
        public final boolean p;
        public final C1581930r9w q;
        public final /* synthetic */ ContentSectionProvider r;

        public final boolean LJIIJJI() {
            AbstractC1582200rAN abstractC1582200rAN = this.r.LIZ;
            if (abstractC1582200rAN == null || !abstractC1582200rAN.LJJJZ()) {
                return false;
            }
            return true;
        }

        public final boolean LJIILIIL() {
            AbstractC1582200rAN abstractC1582200rAN = this.r.LIZ;
            if (abstractC1582200rAN == null || !abstractC1582200rAN.LJJL()) {
                return false;
            }
            return true;
        }

        public final boolean LJIIIIZZ() {
            C1575450qzU c1575450qzULJJJI;
            C1575360qzL c1575360qzL;
            AbstractC1582200rAN abstractC1582200rAN = this.r.LIZ;
            if (abstractC1582200rAN == null || (c1575450qzULJJJI = abstractC1582200rAN.LJJJI()) == null || (c1575360qzL = c1575450qzULJJJI.LJI) == null || !c1575360qzL.LIZ) {
                return false;
            }
            return true;
        }

        public final boolean LJIIL() {
            CommentFlowContext commentFlowContextLJJIL;
            InterfaceC1575530qzc interfaceC1575530qzcLJJJJI = this.b.LJJJJI();
            if (interfaceC1575530qzcLJJJJI != null && interfaceC1575530qzcLJJJJI.mW0() && ((commentFlowContextLJJIL = this.b.LJJIL()) == null || !C1576120r0Z.LIZ(commentFlowContextLJJIL))) {
                return true;
            }
            return false;
        }

        public final String LJIIIZ() {
            C1575360qzL c1575360qzL;
            String str;
            if (this.b.LJJJLZIJ()) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1191d3);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                return strLJJIII;
            }
            C1575450qzU c1575450qzULJJJI = this.b.LJJJI();
            if (c1575450qzULJJJI != null && (c1575360qzL = c1575450qzULJJJI.LJI) != null && (str = c1575360qzL.LIZLLL) != null && str.length() > 0) {
                return str;
            }
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11ae81);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            return strLJJIII2;
        }

        public final void LJIIJ() {
            InterfaceC1635730sYi interfaceC1635730sYi = this.i;
            if (interfaceC1635730sYi != null) {
                ContentSectionProvider contentSectionProvider = this.r;
                contentSectionProvider.LIZJ.add(interfaceC1635730sYi.iu().onValueChanged().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, contentSectionProvider, 198), 308)));
            }
        }

        public final void LJII() {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCZ0;
            C1575450qzU c1575450qzULJJJI;
            C1575360qzL c1575360qzL;
            AbstractC1582200rAN abstractC1582200rAN;
            C1575450qzU c1575450qzULJJJI2;
            C1575360qzL c1575360qzL2;
            ITabItem iTabItem;
            C1575450qzU c1575450qzULJJJI3;
            C1575360qzL c1575360qzL3;
            ITabItem iTabItem2;
            if (LJIIIIZZ()) {
                AbstractC1582200rAN abstractC1582200rAN2 = this.r.LIZ;
                if (abstractC1582200rAN2 != null) {
                    abstractC1582200rAN2.LJJIJ(false);
                }
                HSImageView hSImageView = this.c;
                IImageModel entranceImg = null;
                if (hSImageView != null) {
                    hSImageView.setBackground(null);
                }
                if (LJIILIIL() && (abstractC1582200rAN = this.r.LIZ) != null && (c1575450qzULJJJI2 = abstractC1582200rAN.LJJJI()) != null && (c1575360qzL2 = c1575450qzULJJJI2.LJI) != null && (iTabItem = c1575360qzL2.LIZJ) != null && iTabItem.getEntranceImg() != null) {
                    HSImageView hSImageView2 = this.c;
                    AbstractC1582200rAN abstractC1582200rAN3 = this.r.LIZ;
                    if (abstractC1582200rAN3 != null && (c1575450qzULJJJI3 = abstractC1582200rAN3.LJJJI()) != null && (c1575360qzL3 = c1575450qzULJJJI3.LJI) != null && (iTabItem2 = c1575360qzL3.LIZJ) != null) {
                        entranceImg = iTabItem2.getEntranceImg();
                    }
                    ImageUtil.LJ(hSImageView2, entranceImg, 0);
                    return;
                }
                HSImageView hSImageView3 = this.c;
                if (hSImageView3 == null) {
                    return;
                }
                hSImageView3.setActualImageResource(R.drawable.__res_0x7f086d4c);
                return;
            }
            BarrageView barrageView = this.d;
            if (barrageView != null) {
                barrageView.LIZ();
            }
            AbstractC1582200rAN abstractC1582200rAN4 = this.r.LIZ;
            if (abstractC1582200rAN4 != null) {
                abstractC1582200rAN4.LJJIJ(false);
            }
            if (!C1414530mnw.LIZ.getValue().booleanValue()) {
                AbstractC1582200rAN abstractC1582200rAN5 = this.r.LIZ;
                if (abstractC1582200rAN5 != null && (c1575450qzULJJJI = abstractC1582200rAN5.LJJJI()) != null && (c1575360qzL = c1575450qzULJJJI.LJI) != null) {
                    c1575360qzL.LIZIZ = false;
                }
                InterfaceC1635730sYi interfaceC1635730sYi = this.i;
                if (interfaceC1635730sYi != null && (interfaceC1162204ZtCZ0 = interfaceC1635730sYi.CZ0()) != null) {
                    interfaceC1162204ZtCZ0.setValue(Boolean.FALSE);
                }
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setText(LJIIIZ());
            }
            AbstractC1582200rAN abstractC1582200rAN6 = this.r.LIZ;
            if (abstractC1582200rAN6 == null) {
                return;
            }
            abstractC1582200rAN6.LJJLIIIJLJLI();
        }

        public final void LJIILJJIL(FusionEmoji fusionEmoji, boolean z) {
            EditText editText;
            Editable editableText;
            long jLongValue;
            Intrinsics.checkNotNullParameter(fusionEmoji, "fusionEmoji");
            AbstractC1582200rAN abstractC1582200rAN = this.r.LIZ;
            if (abstractC1582200rAN != null && (editText = abstractC1582200rAN.LJIIIZ) != null && (editableText = editText.getEditableText()) != null) {
                InterfaceC1576960r1v interfaceC1576960r1vLIZLLL = C1578090r3k.LIZLLL();
                if (interfaceC1576960r1vLIZLLL != null) {
                    Long l = fusionEmoji.c;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    interfaceC1576960r1vLIZLLL.LIZ(jLongValue, fusionEmoji, System.currentTimeMillis());
                }
                Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(fusionEmoji.f);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS18S0410000_32(this.r, fusionEmoji, z, this, editableText, 1), 308), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(fusionEmoji, 691), 308));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Type inference failed for: r0v5, types: [X.0r9y] */
        /* JADX WARN: Type inference failed for: r0v7, types: [X.0r9w] */
        public ContentSectionController(ContentSectionProvider contentSectionProvider, View view, final AbstractC1582200rAN panelBridge) {
            super(view, panelBridge);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
            this.r = contentSectionProvider;
            this.i = C1635900sYz.LJIIIIZZ();
            this.k = 15.0f;
            this.l = new CopyOnWriteArrayList<>();
            this.o = new TextWatcher() { // from class: X.0r9y
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    CharSequence text;
                    final ContentSectionProvider.ContentSectionController contentSectionController;
                    GradientEditText gradientEditText;
                    GradientEditText gradientEditText2 = this.a.f;
                    if (gradientEditText2 == null || (text = gradientEditText2.getText()) == null) {
                        text = "";
                    }
                    if (TextUtils.isEmpty(text)) {
                        panelBridge.LIZLLL(false);
                        TextView textView = this.a.g;
                        if (textView != null) {
                            UtilityKotlinExtentionsKt.LJIL(textView);
                        }
                    } else {
                        panelBridge.LIZLLL(true);
                        TextView textView2 = this.a.g;
                        if (textView2 != null) {
                            UtilityKotlinExtentionsKt.LJIJI(textView2);
                        }
                    }
                    if (panelBridge.LJJIJIL() != InputSectionType.NONE && (gradientEditText = (contentSectionController = this.a).f) != null) {
                        final AbstractC1582200rAN abstractC1582200rAN = panelBridge;
                        TimonTransmit.android_view_View_post(gradientEditText, new Runnable() { // from class: X.0r9x
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int height;
                                ContentSectionProvider.ContentSectionController contentSectionController2 = contentSectionController;
                                GradientEditText gradientEditText3 = contentSectionController2.f;
                                if (gradientEditText3 != null) {
                                    height = gradientEditText3.getHeight();
                                } else {
                                    height = contentSectionController2.n;
                                }
                                ContentSectionProvider.ContentSectionController contentSectionController3 = contentSectionController;
                                if (contentSectionController3.n != height) {
                                    contentSectionController3.n = height;
                                    abstractC1582200rAN.LJJLIIIJLJLI();
                                }
                            }
                        });
                    }
                    AbstractC1582200rAN abstractC1582200rAN2 = panelBridge;
                    abstractC1582200rAN2.LJIILIIL = abstractC1582200rAN2.LJIIL;
                    abstractC1582200rAN2.LJIIL = 0;
                    ContentSectionProvider.ContentSectionController contentSectionController2 = this.a;
                    GradientEditText gradientEditText3 = contentSectionController2.f;
                    if (gradientEditText3 != null) {
                        TokenCert tokenCert = C1583280rC7.LIZ;
                        contentSectionController2.f6611m = C1583280rC7.LIZJ(gradientEditText3, contentSectionController2.LJIILIIL());
                    }
                    if (editable != null) {
                        Iterator<TextWatcher> it = this.a.l.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            it.next().afterTextChanged(editable);
                        }
                    }
                    this.a.h = System.currentTimeMillis();
                }
            };
            this.p = panelBridge.LJJLI();
            this.q = new InputFilter() { // from class: X.0r9w
                @Override // android.text.InputFilter
                public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                    String strRy;
                    if (this.a.LJIIL()) {
                        Context contextLJJIJL = this.a.b.LJJIJL();
                        InterfaceC1575530qzc interfaceC1575530qzcLJJJJI = this.a.b.LJJJJI();
                        if (interfaceC1575530qzcLJJJJI != null) {
                            strRy = interfaceC1575530qzcLJJJJI.ry();
                        } else {
                            strRy = null;
                        }
                        C1478810oTc.LIZIZ(contextLJJIJL, strRy);
                        return "";
                    }
                    return "";
                }
            };
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
        ContentSectionController contentSectionController = this.LJ;
        if (contentSectionController != null) {
            contentSectionController.r.LIZJ.clear();
            contentSectionController.j = false;
            contentSectionController.l.clear();
            InterfaceC1576960r1v interfaceC1576960r1vLIZLLL = C1578090r3k.LIZLLL();
            if (interfaceC1576960r1vLIZLLL != null) {
                interfaceC1576960r1vLIZLLL.LJFF();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0r9z] */
    public ContentSectionProvider() {
        Integer value = new SettingKey<Integer>() { // from class: X.04Vb
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LIZLLL = value.intValue();
        this.LJFF = new InterfaceC1582240rAR() { // from class: X.0r9z
            @Override // X.InterfaceC1582240rAR
            public final int LJ() {
                ContentSectionProvider.ContentSectionController contentSectionController = this.LIZ.LJ;
                if (contentSectionController != null) {
                    return contentSectionController.f6611m;
                }
                return 0;
            }

            @Override // X.InterfaceC1582240rAR
            public final long LJIJJ() {
                ContentSectionProvider.ContentSectionController contentSectionController = this.LIZ.LJ;
                if (contentSectionController != null) {
                    return contentSectionController.h;
                }
                return 0L;
            }

            @Override // X.InterfaceC1582240rAR
            public final void stopLoading() {
                ContentSectionProvider.ContentSectionController contentSectionController = this.LIZ.LJ;
                if (contentSectionController != null) {
                    contentSectionController.j = false;
                    if (!contentSectionController.LJIIIIZZ()) {
                        BarrageView barrageView = contentSectionController.d;
                        if (barrageView != null) {
                            barrageView.LIZIZ(false);
                        }
                        AbstractC1582200rAN abstractC1582200rAN = contentSectionController.r.LIZ;
                        if (abstractC1582200rAN != null) {
                            abstractC1582200rAN.LJJLIIIJLJLI();
                        }
                    }
                }
            }

            @Override // X.InterfaceC1582240rAR
            public final int[] LJIILIIL() {
                EditText editText;
                AbstractC1582200rAN abstractC1582200rAN = this.LIZ.LIZ;
                if (abstractC1582200rAN != null && (editText = abstractC1582200rAN.LJIIIZ) != null) {
                    return new int[]{editText.getSelectionStart(), editText.getSelectionEnd()};
                }
                return new int[]{0, 0};
            }

            @Override // X.InterfaceC1582240rAR
            public final void LIZJ() {
                int length;
                EditText editText;
                EditText editText2;
                Editable text;
                try {
                    AbstractC1582200rAN abstractC1582200rAN = this.LIZ.LIZ;
                    if (abstractC1582200rAN != null && (editText2 = abstractC1582200rAN.LJIIIZ) != null && (text = editText2.getText()) != null) {
                        length = text.length();
                    } else {
                        length = 0;
                    }
                    AbstractC1582200rAN abstractC1582200rAN2 = this.LIZ.LIZ;
                    if (abstractC1582200rAN2 != null && (editText = abstractC1582200rAN2.LJIIIZ) != null) {
                        editText.setSelection(length);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.pro4.ContentSectionProvider$sectionBridge$1", "moveSelectionToLast", "java/lang/Exception", ProfileManager.VERSION);
                    LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                    StackTraceElement[] stackTrace = e.getStackTrace();
                    liveTraceLoggerInst.getClass();
                    AbstractC212611182c.LJIILJJIL(stackTrace, 6);
                }
            }

            @Override // X.InterfaceC1582240rAR
            public final void LJFF(FusionEmoji emoji) {
                Intrinsics.checkNotNullParameter(emoji, "emoji");
                ContentSectionProvider.ContentSectionController contentSectionController = this.LIZ.LJ;
                if (contentSectionController != null) {
                    contentSectionController.LJIILJJIL(emoji, false);
                }
            }

            @Override // X.InterfaceC1582240rAR
            public final void LJIJI(FusionEmoji emoji) {
                Intrinsics.checkNotNullParameter(emoji, "emoji");
                ContentSectionProvider.ContentSectionController contentSectionController = this.LIZ.LJ;
                if (contentSectionController != null) {
                    contentSectionController.LJIILJJIL(emoji, true);
                }
            }

            @Override // X.InterfaceC1582240rAR
            public final void LJIIJ(TextWatcher watcher) {
                CopyOnWriteArrayList<TextWatcher> copyOnWriteArrayList;
                Intrinsics.checkNotNullParameter(watcher, "watcher");
                ContentSectionProvider.ContentSectionController contentSectionController = this.LIZ.LJ;
                if (contentSectionController != null && (copyOnWriteArrayList = contentSectionController.l) != null) {
                    copyOnWriteArrayList.add(watcher);
                }
            }

            @Override // X.InterfaceC1582240rAR
            public final void LJIIL(IActivityEmoji activityEmoji) {
                int length;
                EditText editText;
                Editable editableText;
                Intrinsics.checkNotNullParameter(activityEmoji, "activityEmoji");
                AbstractC1582200rAN abstractC1582200rAN = this.LIZ.LIZ;
                if (abstractC1582200rAN != null && (editText = abstractC1582200rAN.LJIIIZ) != null && (editableText = editText.getEditableText()) != null) {
                    length = ((C1582100rAD[]) editableText.getSpans(0, editableText.length(), C1582100rAD.class)).length;
                } else {
                    length = 0;
                }
                int i = this.LIZ.LIZLLL;
                if (length >= i) {
                    ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a1af, Integer.valueOf(i)));
                } else {
                    Observable.just(activityEmoji).flatMap(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32((Bitmap) null, 692), 25)).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this.LIZ, activityEmoji, 199), 308), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(activityEmoji, 693), 308));
                }
            }

            @Override // X.InterfaceC1582240rAR
            public final void LJIIJJI(ITabItem tabItem) {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCZ0;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCZ02;
                HSImageView hSImageView;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCZ03;
                C1575360qzL c1575360qzL;
                Intrinsics.checkNotNullParameter(tabItem, "tabItem");
                ContentSectionProvider.ContentSectionController contentSectionController = this.LIZ.LJ;
                if (contentSectionController != null) {
                    if (contentSectionController.LJIIIIZZ()) {
                        if (tabItem.getStyle() == 21) {
                            C1575450qzU c1575450qzULJJJI = contentSectionController.b.LJJJI();
                            if (c1575450qzULJJJI != null && (c1575360qzL = c1575450qzULJJJI.LJI) != null) {
                                c1575360qzL.LIZLLL = null;
                            }
                            InterfaceC1635730sYi interfaceC1635730sYi = contentSectionController.i;
                            if (interfaceC1635730sYi != null && (interfaceC1162204ZtCZ03 = interfaceC1635730sYi.CZ0()) != null) {
                                interfaceC1162204ZtCZ03.setValue(Boolean.FALSE);
                            }
                            TextView textView = contentSectionController.g;
                            if (textView != null) {
                                textView.setText(contentSectionController.LJIIIZ());
                            }
                            if (!contentSectionController.p && (hSImageView = contentSectionController.c) != null) {
                                hSImageView.setActualImageResource(R.drawable.__res_0x7f086d4c);
                                return;
                            }
                            return;
                        }
                        TextView textView2 = contentSectionController.g;
                        if (textView2 != null) {
                            textView2.setText(tabItem.getCommentToast());
                        }
                        InterfaceC1635730sYi interfaceC1635730sYi2 = contentSectionController.i;
                        if (interfaceC1635730sYi2 != null && (interfaceC1162204ZtCZ02 = interfaceC1635730sYi2.CZ0()) != null) {
                            interfaceC1162204ZtCZ02.setValue(Boolean.TRUE);
                        }
                        if (contentSectionController.p) {
                            return;
                        }
                        HSImageView hSImageView2 = contentSectionController.c;
                        if (hSImageView2 != null) {
                            hSImageView2.setBackground(null);
                        }
                        ImageUtil.LJ(contentSectionController.c, tabItem.getEntranceImg(), 0);
                        return;
                    }
                    if (tabItem.getStyle() == 21) {
                        contentSectionController.LJII();
                        return;
                    }
                    TextView textView3 = contentSectionController.g;
                    if (textView3 != null) {
                        textView3.setText(tabItem.getCommentToast());
                    }
                    InterfaceC1635730sYi interfaceC1635730sYi3 = contentSectionController.i;
                    if (interfaceC1635730sYi3 == null || (interfaceC1162204ZtCZ0 = interfaceC1635730sYi3.CZ0()) == null) {
                        return;
                    }
                    interfaceC1162204ZtCZ0.setValue(Boolean.TRUE);
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:235:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017d  */
    @Override // X.InterfaceC1582650rB6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJII(X.AbstractC1582200rAN r19) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 1510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider.LJII(X.0rAN):android.view.View");
    }
}
