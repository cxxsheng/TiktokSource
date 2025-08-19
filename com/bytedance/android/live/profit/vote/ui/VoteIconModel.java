package com.bytedance.android.live.profit.vote.ui;

import X.C06SV;
import X.C07VH;
import X.C0AQE;
import X.C0PBC;
import X.C0PW7;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15OF;
import X.C1627830sLy;
import X.C17CZ;
import X.C17NY;
import X.C17OH;
import X.C17OI;
import X.C17OJ;
import X.C17OK;
import X.C17OM;
import X.C17ON;
import X.C17OO;
import X.C17OT;
import X.C17OU;
import X.C17OV;
import X.C17OW;
import X.C17S1;
import X.C19907412o1;
import X.C20936016pX;
import X.C21060717Na;
import X.C658270Pl8;
import X.InterfaceC1486810ogW;
import X.InterfaceC1628150sMU;
import X.InterfaceC1642330sjM;
import X.InterfaceC20867216eR;
import X.InterfaceC21071517Re;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS130S0100000_43;
import Y.AUListenerS226S0100000_43;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.arch.mvvm.StateBuffer;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.vote.VoteState;
import com.bytedance.android.live.profit.vote.VoteUtilsKt;
import com.bytedance.android.live.profit.vote.model.VoteConfig;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.sti.IRevIconModel;
import com.bytedance.android.livesdk.revenue.sti.RevStiElementType;
import com.bytedance.android.scope.ScopeManager;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes39.dex */
public final class VoteIconModel extends C17S1<C17OM> implements C07VH {
    public final VoteViewModel f;
    public final C17NY g;
    public final InterfaceC1628150sMU h;
    public final InterfaceC1642330sjM i;
    public final C21060717Na j;
    public C17OU k;
    public C17OV l;

    /* renamed from: m, reason: collision with root package name */
    public final C17OT f6058m;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void onClick() {
        LJJIIJZLJL();
    }

    @Override // X.C07VH
    public final void onStart() {
        this.h.OF0(VoteIconModel.class, new ALambdaS874S0100000_43(this, 47));
    }

    @Override // X.C17S1
    public final void LJJII() {
        StateBuffer stateBufferLIZ = StateBuffer.Companion.LIZ(new ALambdaS980S0100000_43(this, 44));
        Disposable disposableSubscribe = stateBufferLIZ.subscribe(new AConsumerS130S0100000_43((Function1) new VoteIconModel$onCreate$1(this), 146));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIJI(disposableSubscribe);
        C0PBC.LIZJ(this.f.g).subscribe(stateBufferLIZ);
    }

    public final void LJJIIJZLJL() {
        if (this.i.isAnchor()) {
            C1148580fsz c1148580fsz = new C1148580fsz();
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_anchorcheck_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        } else {
            Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString()));
            C1148580fsz c1148580fsz2 = new C1148580fsz();
            new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(mapMapOf);
            C20936016pX c20936016pX2 = new C20936016pX();
            c20936016pX2.LIZIZ(LogCommon.ROOM);
            c20936016pX2.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
            RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
            if (objLJFF2 != null) {
                ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_audiencecheck_click", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        this.g.LIZ(null);
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final InterfaceC21071517Re LJIIIIZZ(Object state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (Intrinsics.areEqual(state, C17ON.LIZ)) {
            this.k = null;
        } else {
            if (this.k == null) {
                this.k = new C17OU(this);
            }
            C17OU c17ou = this.k;
            if (c17ou != null) {
                return c17ou.LIZ;
            }
        }
        return null;
    }

    public final void LJJIIJ(C17OO c17oo) {
        Disposable disposableSubscribe = C0PBC.LIZJ(c17oo.LIZLLL).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(this, c17oo, 58), 146));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIIJJI(disposableSubscribe);
    }

    public final void LJJIIZ(C17OO c17oo) {
        boolean z;
        float f;
        String strLJ;
        TextView textView;
        List<C0AQE> list = c17oo.LIZLLL.c;
        if (list.size() >= 2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            list = null;
        }
        List<C0AQE> list2 = list;
        if (list2 != null) {
            C0AQE left = list2.get(0);
            C0AQE right = list2.get(1);
            C17OT c17ot = this.f6058m;
            c17ot.getClass();
            Intrinsics.checkNotNullParameter(left, "left");
            Intrinsics.checkNotNullParameter(right, "right");
            C17OV c17ov = c17ot.LIZ.l;
            C17OU c17ou = c17ot.LIZ.k;
            if (c17ou != null) {
                c17ou.LJIIZILJ.clear();
                long j = left.LIZ;
                long j2 = right.LIZ;
                if (j == j2) {
                    f = 0.5f;
                } else if (j <= 0) {
                    f = 0.0f;
                } else if (j2 <= 0) {
                    f = 1.0f;
                } else {
                    f = j / (j + j2);
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(c17ou.LJIJ, RangesKt___RangesKt.coerceIn(f, 0.2f, 0.8f));
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS226S0100000_43(c17ou, 5));
                CompositeDisposable cd = c17ou.LJIIZILJ;
                Intrinsics.checkNotNullParameter(cd, "cd");
                RxUtilKt.LIZIZ(RxUtilKt.LIZ(valueAnimatorOfFloat, false), cd);
                valueAnimatorOfFloat.start();
                if (c17ou.LJIJJ.getCurrentState() instanceof C17OK) {
                    strLJ = c17ou.LJIJJ.getContext().getString(R.string.__res_0x7f11b298);
                } else {
                    Context context = c17ou.LJIJJ.getContext();
                    Intrinsics.checkNotNullParameter(context, "context");
                    List<C0AQE> list3 = c17oo.LIZLLL.c;
                    if (list3.size() < 2) {
                        list3 = null;
                    }
                    List<C0AQE> list4 = list3;
                    if (list4 == null) {
                        strLJ = "";
                    } else {
                        C0AQE c0aqe = list4.get(0);
                        C0AQE c0aqe2 = list4.get(1);
                        if (c17oo.LIZJ.c == VoteState.FINISHED) {
                            if (VoteUtilsKt.LJFF(c17oo)) {
                                if (VoteConfig.LIZJ() == VoteConfig.Plan.C) {
                                    int i = C19907412o1.LIZ[VoteUtilsKt.LIZ(c0aqe, c0aqe2).ordinal()];
                                    if (i != 1) {
                                        if (i != 2) {
                                            if (i == 3) {
                                                strLJ = context.getString(R.string.__res_0x7f11b299);
                                                Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
                                            } else {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        } else {
                                            strLJ = context.getString(R.string.__res_0x7f11b29d);
                                            Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
                                        }
                                    } else {
                                        strLJ = context.getString(R.string.__res_0x7f11b29c);
                                        Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
                                    }
                                } else {
                                    int i2 = C19907412o1.LIZ[VoteUtilsKt.LIZ(c0aqe, c0aqe2).ordinal()];
                                    if (i2 != 1) {
                                        if (i2 != 2) {
                                            if (i2 == 3) {
                                                strLJ = context.getString(R.string.__res_0x7f11b299);
                                                Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
                                            } else {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        } else {
                                            strLJ = context.getString(R.string.__res_0x7f11b29b);
                                            Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
                                        }
                                    } else {
                                        strLJ = context.getString(R.string.__res_0x7f11b29a);
                                        Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
                                    }
                                }
                            } else {
                                int i3 = C19907412o1.LIZ[VoteUtilsKt.LIZ(c0aqe, c0aqe2).ordinal()];
                                if (i3 != 1) {
                                    if (i3 != 2) {
                                        if (i3 == 3) {
                                            strLJ = context.getString(R.string.__res_0x7f11b299);
                                            Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } else {
                                        strLJ = VoteUtilsKt.LJ(c0aqe2);
                                    }
                                } else {
                                    strLJ = VoteUtilsKt.LJ(c0aqe);
                                }
                            }
                        } else if (VoteUtilsKt.LJFF(c17oo)) {
                            int i4 = C19907412o1.LIZIZ[VoteConfig.LIZJ().ordinal()];
                            if (i4 != 1) {
                                if (i4 != 2) {
                                    if (i4 == 3) {
                                        strLJ = context.getString(R.string.__res_0x7f11b2a3);
                                        Intrinsics.checkNotNull(strLJ);
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    int i5 = C19907412o1.LIZ[VoteUtilsKt.LIZ(c0aqe, c0aqe2).ordinal()];
                                    if (i5 != 1) {
                                        if (i5 != 2) {
                                            if (i5 == 3) {
                                                strLJ = context.getString(R.string.__res_0x7f11b29e);
                                                Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
                                            } else {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        } else {
                                            strLJ = context.getString(R.string.__res_0x7f11b2a2);
                                            Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
                                        }
                                    } else {
                                        strLJ = context.getString(R.string.__res_0x7f11b2a1);
                                        Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
                                    }
                                }
                            } else {
                                int i6 = C19907412o1.LIZ[VoteUtilsKt.LIZ(c0aqe, c0aqe2).ordinal()];
                                if (i6 != 1) {
                                    if (i6 != 2) {
                                        if (i6 == 3) {
                                            strLJ = context.getString(R.string.__res_0x7f11b29e);
                                            Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } else {
                                        strLJ = context.getString(R.string.__res_0x7f11b2a0);
                                        Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
                                    }
                                } else {
                                    strLJ = context.getString(R.string.__res_0x7f11b29f);
                                    Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
                                }
                            }
                        } else {
                            int i7 = C19907412o1.LIZ[VoteUtilsKt.LIZ(c0aqe, c0aqe2).ordinal()];
                            if (i7 != 1) {
                                if (i7 != 2) {
                                    if (i7 == 3) {
                                        strLJ = context.getString(R.string.__res_0x7f11b29e);
                                        Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    strLJ = VoteUtilsKt.LJ(c0aqe2);
                                }
                            } else {
                                strLJ = VoteUtilsKt.LJ(c0aqe);
                            }
                        }
                    }
                    int iCodePointCount = strLJ.codePointCount(0, strLJ.length());
                    if (iCodePointCount == 4) {
                        Sequence sequence = SequencesKt__SequenceBuilderKt.sequence(new VoteTextMapper$getComposedVoteText$seq$1(iCodePointCount, strLJ, null));
                        Iterator it = sequence.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                int iIntValue = ((Number) it.next()).intValue();
                                if (19968 > iIntValue || iIntValue >= 40870) {
                                    break;
                                }
                            } else {
                                int[] intArray = CollectionsKt___CollectionsKt.toIntArray(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.plus(SequencesKt___SequencesKt.plus((Sequence<? extends int>) SequencesKt___SequencesKt.take(sequence, 2), 10), SequencesKt___SequencesKt.drop(sequence, 2))));
                                strLJ = new String(intArray, 0, intArray.length);
                                break;
                            }
                        }
                    }
                }
                Intrinsics.checkNotNull(strLJ);
                if (!Intrinsics.areEqual(strLJ, c17ou.LIZ().getText().toString())) {
                    c17ou.LJIJI = !c17ou.LJIJI;
                    c17ou.LIZ().setText(strLJ);
                    AnimatorSet animatorSet = new AnimatorSet();
                    if (!c17ou.LJIJI) {
                        textView = c17ou.LJFF;
                    } else {
                        textView = c17ou.LJI;
                    }
                    ObjectAnimator duration = ObjectAnimator.ofFloat(textView, "alpha", 0.0f).setDuration(67L);
                    Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(c17ou.LIZ(), "alpha", 1.0f).setDuration(67L);
                    Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
                    duration2.setStartDelay(33L);
                    animatorSet.playTogether(duration, duration2);
                    CompositeDisposable cd2 = c17ou.LJIIZILJ;
                    Intrinsics.checkNotNullParameter(cd2, "cd");
                    RxUtilKt.LIZIZ(RxUtilKt.LIZ(animatorSet, false), cd2);
                    animatorSet.start();
                }
            }
        }
    }

    @Override // X.C17S1, com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public void onEntryEvent(C1627830sLy entryView, IRevIconModel.EntryEvent event) {
        Intrinsics.checkNotNullParameter(entryView, "entryView");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == IRevIconModel.EntryEvent.End || event == IRevIconModel.EntryEvent.Skip) {
            this.f6058m.LIZ();
            this.l = null;
        }
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final C1627830sLy LJIJJ(Object obj, Object obj2) {
        C17OO c17ooLIZ;
        C17OM state = (C17OM) obj;
        C17OM c17om = (C17OM) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!(state instanceof C17OH) || ((c17om != null && (c17ooLIZ = c17om.LIZ()) != null && c17ooLIZ.LIZ == ((C17OH) state).LIZ.LIZ) || ((C17OH) state).LIZ.LIZ() < 5000)) {
            this.l = null;
            return null;
        }
        C17OV c17ov = new C17OV(this);
        this.l = c17ov;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c17ov.LIZ, new ACListenerS40S0100000_2(this, 489));
        return new C1627830sLy(c17ov.LIZ, 5000L, 4);
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void LJJIFFI(Object obj, Object obj2, InterfaceC21071517Re interfaceC21071517Re) {
        Long lValueOf;
        Long lValueOf2;
        C17OW c17ow;
        View view;
        HSImageView hSImageView;
        AnimatorSet animatorSet;
        C17OW c17ow2;
        Guideline guideline;
        C17OW c17ow3;
        KtvMusic ktvMusicLIZJ;
        String idString;
        String idString2;
        String str;
        IInteractiveSongUserInfo topUserFlex;
        C17OU c17ou;
        C17OO c17ooLIZ;
        C17OM c17om = (C17OM) obj;
        C17OM curState = (C17OM) obj2;
        Intrinsics.checkNotNullParameter(curState, "curState");
        String str2 = null;
        if (c17om != null && (c17ooLIZ = c17om.LIZ()) != null) {
            lValueOf = Long.valueOf(c17ooLIZ.LIZ);
        } else {
            lValueOf = null;
        }
        C17OO c17ooLIZ2 = curState.LIZ();
        if (c17ooLIZ2 != null) {
            lValueOf2 = Long.valueOf(c17ooLIZ2.LIZ);
        } else {
            lValueOf2 = null;
        }
        if (!Intrinsics.areEqual(lValueOf, lValueOf2) && (c17ou = this.k) != null) {
            c17ou.LIZIZ.setGuidelinePercent(0.5f);
            c17ou.LIZJ.setScaleY(0.0f);
            c17ou.LIZLLL.setScaleY(0.0f);
            c17ou.LJFF.setText("");
            c17ou.LJFF.setAlpha(0.0f);
            c17ou.LJI.setText("");
            c17ou.LJI.setAlpha(0.0f);
            c17ou.LJII.setGuidelineBegin(MathKt__MathJVMKt.roundToInt(C06SV.LIZ(c17ou.LJIJJ.getContext(), 13.0f)));
            c17ou.LJIIIIZZ.setController(null);
            c17ou.LJIIIZ.setGuidelinePercent(1.0f);
            c17ou.LJIIJ.setVisibility(8);
            c17ou.LJIIL.setAlpha(0.0f);
            c17ou.LJIIJJI.setController(null);
            VoteIconModel voteIconModel = c17ou.LJIJJ;
            HSImageView hSImageView2 = c17ou.LJIIJJI;
            voteIconModel.getClass();
            hSImageView2.setScaleX(0.0f);
            hSImageView2.setScaleY(0.0f);
            c17ou.LJIIJJI.setAlpha(1.0f);
            c17ou.LJIILIIL.setVisibility(8);
            c17ou.LJIILL.setAlpha(0.0f);
            c17ou.LJIILJJIL.setController(null);
            VoteIconModel voteIconModel2 = c17ou.LJIJJ;
            HSImageView hSImageView3 = c17ou.LJIILJJIL;
            voteIconModel2.getClass();
            hSImageView3.setScaleX(0.0f);
            hSImageView3.setScaleY(0.0f);
            c17ou.LJIILJJIL.setAlpha(1.0f);
            c17ou.LJIILLIIL = false;
            c17ou.LJIIZILJ.clear();
            c17ou.LJIJ = 0.5f;
            c17ou.LJIJI = true;
        }
        if (curState instanceof C17OH) {
            C17OH c17oh = (C17OH) curState;
            this.f6058m.LIZJ(c17oh.LIZ);
            LJJIIJ(c17oh.LIZ);
            Disposable disposableSubscribe = c17oh.LIZIZ.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 261), 146));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            LJIIJJI(disposableSubscribe);
            this.f6058m.LIZIZ(false);
        } else if (curState instanceof C17OI) {
            this.f6058m.LIZ();
            C17OI c17oi = (C17OI) curState;
            this.f6058m.LIZJ(c17oi.LIZ);
            LJJIIJ(c17oi.LIZ);
            this.f6058m.LIZIZ(true);
            C17OU c17ou2 = this.k;
            if (c17ou2 != null && (c17ow3 = c17ou2.LIZ) != null) {
                c17ow3.setLabel(null);
            }
        } else if (curState instanceof C17OK) {
            this.f6058m.LIZ();
            C17OK c17ok = (C17OK) curState;
            this.f6058m.LIZJ(c17ok.LIZ);
            LJJIIJ(c17ok.LIZ);
            this.f6058m.LIZIZ(false);
            C17OU c17ou3 = this.k;
            if (c17ou3 != null && (guideline = c17ou3.LJII) != null) {
                guideline.setGuidelinePercent(0.5f);
            }
            C17OU c17ou4 = this.k;
            if (c17ou4 != null && (c17ow2 = c17ou4.LIZ) != null) {
                c17ow2.setLabel(null);
            }
        } else if (curState instanceof C17OJ) {
            this.f6058m.LIZ();
            C17OJ c17oj = (C17OJ) curState;
            this.f6058m.LIZJ(c17oj.LIZ);
            LJJIIZ(c17oj.LIZ);
            this.f6058m.LIZIZ(false);
            C17OT c17ot = this.f6058m;
            C17OO vote = c17oj.LIZ;
            c17ot.getClass();
            Intrinsics.checkNotNullParameter(vote, "vote");
            C17OV c17ov = c17ot.LIZ.l;
            C17OU c17ou5 = c17ot.LIZ.k;
            if (c17ou5 != null) {
                List<C0AQE> list = vote.LIZLLL.c;
                if (list.size() >= 2) {
                    Pair pair = TuplesKt.to(Long.valueOf(list.get(0).LIZ), Long.valueOf(list.get(1).LIZ));
                    long jLongValue = ((Number) pair.getFirst()).longValue();
                    long jLongValue2 = ((Number) pair.getSecond()).longValue();
                    c17ou5.LIZ.setLabel(null);
                    c17ou5.LJII.setGuidelinePercent(0.5f);
                    if (jLongValue == jLongValue2) {
                        animatorSet = C15OF.LIZJ(c17ou5.LIZ(), 0.0f, 1.05f, 1.0f);
                        animatorSet.setDuration(333L);
                    } else {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c17ou5.LJIIIZ, "guidelinePercent", 1.0f, 0.0f);
                        objectAnimatorOfFloat.setDuration(233L);
                        objectAnimatorOfFloat.setStartDelay(200L);
                        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                        TextView textViewLIZ = c17ou5.LIZ();
                        if (jLongValue < jLongValue2) {
                            c17ou5.LJIILIIL.setVisibility(0);
                            view = c17ou5.LJIILL;
                            hSImageView = c17ou5.LJIILJJIL;
                        } else {
                            c17ou5.LJIIJ.setVisibility(0);
                            view = c17ou5.LJIIL;
                            hSImageView = c17ou5.LJIIJJI;
                        }
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse("asset://com.ss.android.ies.live.sdk/vote_shine.webp"));
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat2.setDuration(200L);
                        objectAnimatorOfFloat2.setStartDelay(200L);
                        AnimatorSet animatorSetLIZJ = C15OF.LIZJ(hSImageView, 0.0f, 1.0f);
                        animatorSetLIZJ.setDuration(400L);
                        animatorSetLIZJ.setStartDelay(433L);
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(hSImageView, "alpha", 1.0f, 0.0f);
                        objectAnimatorOfFloat3.setDuration(300L);
                        objectAnimatorOfFloat3.setStartDelay(633L);
                        C15OF.LIZIZ(objectAnimatorOfFloat3, new ALambdaS898S0100000_14(hSImageView, 46));
                        AnimatorSet animatorSetLIZJ2 = C15OF.LIZJ(textViewLIZ, 1.0f, 1.05f, 1.0f);
                        animatorSetLIZJ2.setDuration(200L);
                        animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, animatorSetLIZJ, objectAnimatorOfFloat3, animatorSetLIZJ2);
                    }
                    animatorSet.start();
                }
            }
            C17OU c17ou6 = this.k;
            if (c17ou6 != null && (c17ow = c17ou6.LIZ) != null) {
                c17ow.setLabel(null);
            }
        }
        if (c17om == null || ((c17om instanceof C17ON) && !(curState instanceof C17ON))) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C17OO c17ooLIZ3 = curState.LIZ();
            if (c17ooLIZ3 != null) {
                VoteUtilsKt.LJII(linkedHashMap, c17ooLIZ3);
            }
            C21060717Na c21060717Na = this.j;
            c21060717Na.LIZIZ(linkedHashMap);
            c21060717Na.LIZ(linkedHashMap);
            c21060717Na.LIZJ(linkedHashMap);
            C0PW7 ktvRoomInfo = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getKtvRoomInfo();
            if (ktvRoomInfo != null && (ktvMusicLIZJ = ktvRoomInfo.LIZJ()) != null) {
                OrderInfo orderInfoLJJI = ktvMusicLIZJ.LJJI();
                if (orderInfoLJJI != null && (topUserFlex = orderInfoLJJI.getTopUserFlex()) != null) {
                    idString = topUserFlex.getIdString();
                } else {
                    idString = null;
                }
                linkedHashMap.put("to_user_id", String.valueOf(idString));
                IBaseUser owner = c21060717Na.b.getRoom().getOwner();
                if (owner != null) {
                    idString2 = owner.getIdString();
                } else {
                    idString2 = null;
                }
                if (idString != null) {
                    str2 = idString;
                }
                if (Intrinsics.areEqual(idString2, str2)) {
                    str = "anchor";
                } else {
                    str = "user";
                }
                linkedHashMap.put("to_user_type", str);
            }
            VoteUtilsKt.LJI(linkedHashMap);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_ksong_poll_icon_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteIconModel(VoteViewModel viewModel, C17NY panelHandler, InterfaceC1628150sMU stiService, InterfaceC1642330sjM roomDataService, C21060717Na etHelper) {
        super(C17ON.LIZ, RevStiElementType.GiftVote.getTypeId());
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(panelHandler, "panelHandler");
        Intrinsics.checkNotNullParameter(stiService, "stiService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(etHelper, "etHelper");
        this.f = viewModel;
        this.g = panelHandler;
        this.h = stiService;
        this.i = roomDataService;
        this.j = etHelper;
        this.f6058m = new C17OT(this);
    }
}
