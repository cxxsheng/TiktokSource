package androidx.transition;

import X.C0IU1;
import X.C1ARE;
import X.C1ARF;
import X.C1CH5;
import X.C1CHV;
import X.C1CHW;
import X.C1CHZ;
import X.C2126008El;
import X.C2215481Bgd;
import X.C2215491Bge;
import X.C2231881CGx;
import X.C2231921CHb;
import X.C2232091CHs;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.collection.RenamedArrayMap;
import androidx.collection.RenamedLongSparseArray;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;
import org.xmlpull.v1.XmlPullParser;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public abstract class Transition implements Cloneable {
    public static final int[] DEFAULT_MATCH_ORDER = {2, 1, 3, 4};
    public static final C1CH5 STRAIGHT_PATH_MOTION = new C1CH5() { // from class: X.1CH6
        @Override // X.C1CH5
        public final Path LIZ(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    };
    public static ThreadLocal<RenamedArrayMap<Animator, C1CHW>> sRunningAnimators = new ThreadLocal<>();
    public ArrayList<C0IU1> mEndValuesList;
    public C1CHZ mEpicenterCallback;
    public RenamedArrayMap<String, String> mNameOverrides;
    public C1ARF mPropagation;
    public ArrayList<C0IU1> mStartValuesList;
    public String mName = getClass().getName();
    public long mStartDelay = -1;
    public long mDuration = -1;
    public TimeInterpolator mInterpolator = null;
    public ArrayList<Integer> mTargetIds = new ArrayList<>();
    public ArrayList<View> mTargets = new ArrayList<>();
    public ArrayList<String> mTargetNames = null;
    public ArrayList<Class> mTargetTypes = null;
    public ArrayList<Integer> mTargetIdExcludes = null;
    public ArrayList<View> mTargetExcludes = null;
    public ArrayList<Class> mTargetTypeExcludes = null;
    public ArrayList<String> mTargetNameExcludes = null;
    public ArrayList<Integer> mTargetIdChildExcludes = null;
    public ArrayList<View> mTargetChildExcludes = null;
    public ArrayList<Class> mTargetTypeChildExcludes = null;
    public C1CHV mStartValues = new C1CHV();
    public C1CHV mEndValues = new C1CHV();
    public TransitionSet mParent = null;
    public int[] mMatchOrder = DEFAULT_MATCH_ORDER;
    public ViewGroup mSceneRoot = null;
    public boolean mCanRemoveViews = false;
    public ArrayList<Animator> mCurrentAnimators = new ArrayList<>();
    public int mNumInstances = 0;
    public boolean mPaused = false;
    public boolean mEnded = false;
    public ArrayList<TransitionListener> mListeners = null;
    public ArrayList<Animator> mAnimators = new ArrayList<>();
    public C1CH5 mPathMotion = STRAIGHT_PATH_MOTION;

    public interface TransitionListener {
        void onTransitionCancel(Transition transition);

        void onTransitionEnd(Transition transition);

        void onTransitionPause(Transition transition);

        void onTransitionResume(Transition transition);

        void onTransitionStart(Transition transition);
    }

    public static boolean isValidMatch(int i) {
        return i >= 1 && i <= 4;
    }

    public abstract void captureEndValues(C0IU1 c0iu1);

    public abstract void captureStartValues(C0IU1 c0iu1);

    public Animator createAnimator(ViewGroup viewGroup, C0IU1 c0iu1, C0IU1 c0iu12) {
        return null;
    }

    public String[] getTransitionProperties() {
        return null;
    }

    public long getDuration() {
        return this.mDuration;
    }

    public C1CHZ getEpicenterCallback() {
        return this.mEpicenterCallback;
    }

    public TimeInterpolator getInterpolator() {
        return this.mInterpolator;
    }

    public String getName() {
        return this.mName;
    }

    public C1CH5 getPathMotion() {
        return this.mPathMotion;
    }

    public C1ARF getPropagation() {
        return this.mPropagation;
    }

    public long getStartDelay() {
        return this.mStartDelay;
    }

    public List<Integer> getTargetIds() {
        return this.mTargetIds;
    }

    public List<String> getTargetNames() {
        return this.mTargetNames;
    }

    public List<Class> getTargetTypes() {
        return this.mTargetTypes;
    }

    public List<View> getTargets() {
        return this.mTargets;
    }

    public String toString() {
        return toString("");
    }

    public Rect getEpicenter() {
        C1CHZ c1chz = this.mEpicenterCallback;
        if (c1chz == null) {
            return null;
        }
        return c1chz.LIZ();
    }

    public static RenamedArrayMap<Animator, C1CHW> getRunningAnimators() {
        RenamedArrayMap<Animator, C1CHW> renamedArrayMap = sRunningAnimators.get();
        if (renamedArrayMap == null) {
            RenamedArrayMap<Animator, C1CHW> renamedArrayMap2 = new RenamedArrayMap<>();
            sRunningAnimators.set(renamedArrayMap2);
            return renamedArrayMap2;
        }
        return renamedArrayMap;
    }

    public void cancel() {
        for (int size = this.mCurrentAnimators.size() - 1; size >= 0; size--) {
            this.mCurrentAnimators.get(size).cancel();
        }
        ArrayList<TransitionListener> arrayList = this.mListeners;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                ((TransitionListener) arrayList2.get(i)).onTransitionCancel(this);
            }
        }
    }

    @Override // 
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Transition mo86clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.mAnimators = new ArrayList<>();
            transition.mStartValues = new C1CHV();
            transition.mEndValues = new C1CHV();
            transition.mStartValuesList = null;
            transition.mEndValuesList = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public void runAnimators() {
        start();
        RenamedArrayMap<Animator, C1CHW> runningAnimators = getRunningAnimators();
        Iterator<Animator> it = this.mAnimators.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (runningAnimators.containsKey(next)) {
                start();
                runAnimator(next, runningAnimators);
            }
        }
        this.mAnimators.clear();
        end();
    }

    public void start() {
        if (this.mNumInstances == 0) {
            ArrayList<TransitionListener> arrayList = this.mListeners;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((TransitionListener) arrayList2.get(i)).onTransitionStart(this);
                }
            }
            this.mEnded = false;
        }
        this.mNumInstances++;
    }

    public Transition() {
    }

    public void end() {
        int i = this.mNumInstances - 1;
        this.mNumInstances = i;
        if (i == 0) {
            ArrayList<TransitionListener> arrayList = this.mListeners;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((TransitionListener) arrayList2.get(i2)).onTransitionEnd(this);
                }
            }
            for (int i3 = 0; i3 < this.mStartValues.LIZJ.size(); i3++) {
                View viewValueAt = this.mStartValues.LIZJ.valueAt(i3);
                if (viewValueAt != null) {
                    ViewCompat.setHasTransientState(viewValueAt, false);
                }
            }
            for (int i4 = 0; i4 < this.mEndValues.LIZJ.size(); i4++) {
                View viewValueAt2 = this.mEndValues.LIZJ.valueAt(i4);
                if (viewValueAt2 != null) {
                    ViewCompat.setHasTransientState(viewValueAt2, false);
                }
            }
            this.mEnded = true;
        }
    }

    public void setCanRemoveViews(boolean z) {
        this.mCanRemoveViews = z;
    }

    public Transition setDuration(long j) {
        this.mDuration = j;
        return this;
    }

    public void setEpicenterCallback(C1CHZ c1chz) {
        this.mEpicenterCallback = c1chz;
    }

    public Transition setInterpolator(TimeInterpolator timeInterpolator) {
        this.mInterpolator = timeInterpolator;
        return this;
    }

    public void setPropagation(C1ARF c1arf) {
        this.mPropagation = c1arf;
    }

    public Transition setSceneRoot(ViewGroup viewGroup) {
        this.mSceneRoot = viewGroup;
        return this;
    }

    public Transition setStartDelay(long j) {
        this.mStartDelay = j;
        return this;
    }

    public Transition addTarget(View view) {
        this.mTargets.add(view);
        return this;
    }

    public Transition removeTarget(Class cls) {
        ArrayList<Class> arrayList = this.mTargetTypes;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    public Transition addTarget(int i) {
        if (i != 0) {
            this.mTargetIds.add(Integer.valueOf(i));
        }
        return this;
    }

    public Transition removeTarget(int i) {
        if (i != 0) {
            this.mTargetIds.remove(Integer.valueOf(i));
        }
        return this;
    }

    public void setPathMotion(C1CH5 c1ch5) {
        if (c1ch5 == null) {
            this.mPathMotion = STRAIGHT_PATH_MOTION;
        } else {
            this.mPathMotion = c1ch5;
        }
    }

    public Transition addListener(TransitionListener transitionListener) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList<>();
        }
        this.mListeners.add(transitionListener);
        return this;
    }

    public Transition addTarget(String str) {
        if (this.mTargetNames == null) {
            this.mTargetNames = new ArrayList<>();
        }
        this.mTargetNames.add(str);
        return this;
    }

    public Transition removeListener(TransitionListener transitionListener) {
        ArrayList<TransitionListener> arrayList = this.mListeners;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(transitionListener);
        if (this.mListeners.size() == 0) {
            this.mListeners = null;
        }
        return this;
    }

    public Transition removeTarget(String str) {
        ArrayList<String> arrayList = this.mTargetNames;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    public Transition addTarget(Class cls) {
        if (this.mTargetTypes == null) {
            this.mTargetTypes = new ArrayList<>();
        }
        this.mTargetTypes.add(cls);
        return this;
    }

    public void animate(Animator animator) {
        if (animator == null) {
            end();
            return;
        }
        if (getDuration() >= 0) {
            animator.setDuration(getDuration());
        }
        if (getStartDelay() >= 0) {
            animator.setStartDelay(getStartDelay());
        }
        if (getInterpolator() != null) {
            animator.setInterpolator(getInterpolator());
        }
        TimonTransmit.android_animation_Animator_addListener(animator, new AnimatorListenerAdapter() { // from class: X.1CHS
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                this.a.end();
                TimonTransmit.android_animation_Animator_removeListener(animator2, this);
            }
        });
        animator.start();
    }

    public void clearValues(boolean z) {
        if (z) {
            this.mStartValues.LIZ.clear();
            this.mStartValues.LIZIZ.clear();
            this.mStartValues.LIZJ.clear();
        } else {
            this.mEndValues.LIZ.clear();
            this.mEndValues.LIZIZ.clear();
            this.mEndValues.LIZJ.clear();
        }
    }

    public void forceToEnd(ViewGroup viewGroup) {
        RenamedArrayMap<Animator, C1CHW> runningAnimators = getRunningAnimators();
        int size = runningAnimators.size();
        if (viewGroup != null) {
            C2215491Bge c2215491Bge = C2215481Bgd.LIZ;
            C2231921CHb c2231921CHb = new C2231921CHb(viewGroup);
            for (int i = size - 1; i >= 0; i--) {
                C1CHW c1chwValueAt = runningAnimators.valueAt(i);
                if (c1chwValueAt.LIZ != null && c2231921CHb.equals(c1chwValueAt.LIZLLL)) {
                    runningAnimators.keyAt(i).end();
                }
            }
        }
    }

    public Transition removeTarget(View view) {
        this.mTargets.remove(view);
        return this;
    }

    public void setMatchOrder(int... iArr) {
        if (iArr != null && iArr.length != 0) {
            for (int i = 0; i < iArr.length; i++) {
                if (isValidMatch(iArr[i])) {
                    if (alreadyContains(iArr, i)) {
                        throw new IllegalArgumentException("matches contains a duplicate value");
                    }
                } else {
                    throw new IllegalArgumentException("matches contains invalid value");
                }
            }
            this.mMatchOrder = (int[]) iArr.clone();
            return;
        }
        this.mMatchOrder = DEFAULT_MATCH_ORDER;
    }

    public static int[] parseMatchOrder(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, Constants.ACCEPT_TIME_SEPARATOR_SP);
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strTrim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(strTrim)) {
                iArr[i] = 3;
            } else if ("instance".equalsIgnoreCase(strTrim)) {
                iArr[i] = 1;
            } else if ("name".equalsIgnoreCase(strTrim)) {
                iArr[i] = 2;
            } else if ("itemId".equalsIgnoreCase(strTrim)) {
                iArr[i] = 4;
            } else if (strTrim.isEmpty()) {
                int[] iArr2 = new int[iArr.length - 1];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                i--;
                iArr = iArr2;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown match type in matchOrder: '");
                sb.append(strTrim);
                sb.append("'");
                throw new InflateException(StringBuilderCache.release(sb));
            }
            i++;
        }
        return iArr;
    }

    public void pause(View view) {
        if (!this.mEnded) {
            RenamedArrayMap<Animator, C1CHW> runningAnimators = getRunningAnimators();
            int size = runningAnimators.size();
            C2215491Bge c2215491Bge = C2215481Bgd.LIZ;
            C2231921CHb c2231921CHb = new C2231921CHb(view);
            for (int i = size - 1; i >= 0; i--) {
                C1CHW c1chwValueAt = runningAnimators.valueAt(i);
                if (c1chwValueAt.LIZ != null && c2231921CHb.equals(c1chwValueAt.LIZLLL)) {
                    runningAnimators.keyAt(i).pause();
                }
            }
            ArrayList<TransitionListener> arrayList = this.mListeners;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((TransitionListener) arrayList2.get(i2)).onTransitionPause(this);
                }
            }
            this.mPaused = true;
        }
    }

    public void resume(View view) {
        if (this.mPaused) {
            if (!this.mEnded) {
                RenamedArrayMap<Animator, C1CHW> runningAnimators = getRunningAnimators();
                int size = runningAnimators.size();
                C2215491Bge c2215491Bge = C2215481Bgd.LIZ;
                C2231921CHb c2231921CHb = new C2231921CHb(view);
                for (int i = size - 1; i >= 0; i--) {
                    C1CHW c1chwValueAt = runningAnimators.valueAt(i);
                    if (c1chwValueAt.LIZ != null && c2231921CHb.equals(c1chwValueAt.LIZLLL)) {
                        runningAnimators.keyAt(i).resume();
                    }
                }
                ArrayList<TransitionListener> arrayList = this.mListeners;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((TransitionListener) arrayList2.get(i2)).onTransitionResume(this);
                    }
                }
            }
            this.mPaused = false;
        }
    }

    public void capturePropagationValues(C0IU1 c0iu1) {
        if (this.mPropagation != null && !((HashMap) c0iu1.LIZ).isEmpty()) {
            this.mPropagation.getClass();
            for (String str : C1ARE.LIZ) {
                if (!((HashMap) c0iu1.LIZ).containsKey(str)) {
                    this.mPropagation.getClass();
                    View view = c0iu1.LIZIZ;
                    Object objValueOf = ((HashMap) c0iu1.LIZ).get("android:visibility:visibility");
                    if (objValueOf == null) {
                        objValueOf = Integer.valueOf(view.getVisibility());
                    }
                    ((HashMap) c0iu1.LIZ).put("android:visibilityPropagation:visibility", objValueOf);
                    int[] iArr = {iRound, 0};
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                    int iRound = iArr[0] + Math.round(view.getTranslationX());
                    iArr[0] = iRound + (view.getWidth() / 2);
                    int iRound2 = iArr[1] + Math.round(view.getTranslationY());
                    iArr[1] = iRound2;
                    iArr[1] = iRound2 + (view.getHeight() / 2);
                    ((HashMap) c0iu1.LIZ).put("android:visibilityPropagation:center", iArr);
                    return;
                }
            }
        }
    }

    public boolean isValidTarget(View view) {
        ArrayList<Class> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.mTargetIdExcludes;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.mTargetExcludes;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class> arrayList5 = this.mTargetTypeExcludes;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.mTargetTypeExcludes.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.mTargetNameExcludes != null && ViewCompat.getTransitionName(view) != null && this.mTargetNameExcludes.contains(ViewCompat.getTransitionName(view))) {
            return false;
        }
        if ((this.mTargetIds.size() == 0 && this.mTargets.size() == 0 && (((arrayList = this.mTargetTypes) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetNames) == null || arrayList2.isEmpty()))) || this.mTargetIds.contains(Integer.valueOf(id)) || this.mTargets.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.mTargetNames;
        if (arrayList6 != null && arrayList6.contains(ViewCompat.getTransitionName(view))) {
            return true;
        }
        if (this.mTargetTypes != null) {
            for (int i2 = 0; i2 < this.mTargetTypes.size(); i2++) {
                if (this.mTargetTypes.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void playTransition(ViewGroup viewGroup) {
        C1CHW c1chw;
        this.mStartValuesList = new ArrayList<>();
        this.mEndValuesList = new ArrayList<>();
        matchStartAndEnd(this.mStartValues, this.mEndValues);
        RenamedArrayMap<Animator, C1CHW> runningAnimators = getRunningAnimators();
        int size = runningAnimators.size();
        C2215491Bge c2215491Bge = C2215481Bgd.LIZ;
        C2231921CHb c2231921CHb = new C2231921CHb(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator animatorKeyAt = runningAnimators.keyAt(i);
            if (animatorKeyAt != null && (c1chw = runningAnimators.get(animatorKeyAt)) != null && c1chw.LIZ != null && c2231921CHb.equals(c1chw.LIZLLL)) {
                C0IU1 c0iu1 = c1chw.LIZJ;
                View view = c1chw.LIZ;
                C0IU1 transitionValues = getTransitionValues(view, true);
                C0IU1 matchedTransitionValues = getMatchedTransitionValues(view, true);
                if ((transitionValues != null || matchedTransitionValues != null) && c1chw.LJ.isTransitionRequired(c0iu1, matchedTransitionValues)) {
                    if (!animatorKeyAt.isRunning() && !animatorKeyAt.isStarted()) {
                        runningAnimators.remove(animatorKeyAt);
                    } else {
                        animatorKeyAt.cancel();
                    }
                }
            }
        }
        createAnimators(viewGroup, this.mStartValues, this.mEndValues, this.mStartValuesList, this.mEndValuesList);
        runAnimators();
    }

    public String toString(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        String strRelease = StringBuilderCache.release(sb);
        if (this.mDuration != -1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("dur(");
            sb2.append(this.mDuration);
            sb2.append(") ");
            strRelease = StringBuilderCache.release(sb2);
        }
        if (this.mStartDelay != -1) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("dly(");
            sb3.append(this.mStartDelay);
            sb3.append(") ");
            strRelease = StringBuilderCache.release(sb3);
        }
        if (this.mInterpolator != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append("interp(");
            sb4.append(this.mInterpolator);
            sb4.append(") ");
            strRelease = StringBuilderCache.release(sb4);
        }
        if (this.mTargetIds.size() > 0 || this.mTargets.size() > 0) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease);
            sb5.append("tgts(");
            String strRelease2 = StringBuilderCache.release(sb5);
            if (this.mTargetIds.size() > 0) {
                for (int i = 0; i < this.mTargetIds.size(); i++) {
                    if (i > 0) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(strRelease2);
                        sb6.append(", ");
                        strRelease2 = StringBuilderCache.release(sb6);
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(strRelease2);
                    sb7.append(this.mTargetIds.get(i));
                    strRelease2 = StringBuilderCache.release(sb7);
                }
            }
            if (this.mTargets.size() > 0) {
                for (int i2 = 0; i2 < this.mTargets.size(); i2++) {
                    if (i2 > 0) {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(strRelease2);
                        sb8.append(", ");
                        strRelease2 = StringBuilderCache.release(sb8);
                    }
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(strRelease2);
                    sb9.append(this.mTargets.get(i2));
                    strRelease2 = StringBuilderCache.release(sb9);
                }
            }
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(strRelease2);
            sb10.append(")");
            return StringBuilderCache.release(sb10);
        }
        return strRelease;
    }

    public static boolean alreadyContains(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    private void runAnimator(Animator animator, final RenamedArrayMap<Animator, C1CHW> renamedArrayMap) {
        if (animator != null) {
            TimonTransmit.android_animation_Animator_addListener(animator, new AnimatorListenerAdapter() { // from class: X.1CH3
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator2) {
                    this.b.mCurrentAnimators.add(animator2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    renamedArrayMap.remove(animator2);
                    this.b.mCurrentAnimators.remove(animator2);
                }
            });
            animate(animator);
        }
    }

    public Transition excludeChildren(View view, boolean z) {
        this.mTargetChildExcludes = excludeView(this.mTargetChildExcludes, view, z);
        return this;
    }

    public Transition excludeTarget(String str, boolean z) {
        this.mTargetNameExcludes = excludeObject(this.mTargetNameExcludes, str, z);
        return this;
    }

    public Transition excludeChildren(Class cls, boolean z) {
        this.mTargetTypeChildExcludes = excludeType(this.mTargetTypeChildExcludes, cls, z);
        return this;
    }

    public Transition excludeTarget(View view, boolean z) {
        this.mTargetExcludes = excludeView(this.mTargetExcludes, view, z);
        return this;
    }

    public C0IU1 getTransitionValues(View view, boolean z) {
        C1CHV c1chv;
        TransitionSet transitionSet = this.mParent;
        if (transitionSet != null) {
            return transitionSet.getTransitionValues(view, z);
        }
        if (z) {
            c1chv = this.mStartValues;
        } else {
            c1chv = this.mEndValues;
        }
        return c1chv.LIZ.get(view);
    }

    private void matchInstances(RenamedArrayMap<View, C0IU1> renamedArrayMap, RenamedArrayMap<View, C0IU1> renamedArrayMap2) {
        C0IU1 c0iu1Remove;
        View view;
        for (int size = renamedArrayMap.size() - 1; size >= 0; size--) {
            View viewKeyAt = renamedArrayMap.keyAt(size);
            if (viewKeyAt != null && isValidTarget(viewKeyAt) && (c0iu1Remove = renamedArrayMap2.remove(viewKeyAt)) != null && (view = c0iu1Remove.LIZIZ) != null && isValidTarget(view)) {
                this.mStartValuesList.add(renamedArrayMap.removeAt(size));
                this.mEndValuesList.add(c0iu1Remove);
            }
        }
    }

    public Transition excludeChildren(int i, boolean z) {
        this.mTargetIdChildExcludes = excludeId(this.mTargetIdChildExcludes, i, z);
        return this;
    }

    public Transition excludeTarget(Class cls, boolean z) {
        this.mTargetTypeExcludes = excludeType(this.mTargetTypeExcludes, cls, z);
        return this;
    }

    public C0IU1 getMatchedTransitionValues(View view, boolean z) {
        ArrayList<C0IU1> arrayList;
        ArrayList<C0IU1> arrayList2;
        TransitionSet transitionSet = this.mParent;
        if (transitionSet != null) {
            return transitionSet.getMatchedTransitionValues(view, z);
        }
        if (z) {
            arrayList = this.mStartValuesList;
        } else {
            arrayList = this.mEndValuesList;
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0IU1 c0iu1 = arrayList.get(i);
            if (c0iu1 == null) {
                return null;
            }
            if (c0iu1.LIZIZ == view) {
                if (i < 0) {
                    return null;
                }
                if (z) {
                    arrayList2 = this.mEndValuesList;
                } else {
                    arrayList2 = this.mStartValuesList;
                }
                return arrayList2.get(i);
            }
        }
        return null;
    }

    public boolean isTransitionRequired(C0IU1 c0iu1, C0IU1 c0iu12) {
        if (c0iu1 == null || c0iu12 == null) {
            return false;
        }
        String[] transitionProperties = getTransitionProperties();
        if (transitionProperties != null) {
            for (String str : transitionProperties) {
                if (!isValueChanged(c0iu1, c0iu12, str)) {
                }
            }
            return false;
        }
        Iterator it = ((HashMap) c0iu1.LIZ).keySet().iterator();
        while (it.hasNext()) {
            if (isValueChanged(c0iu1, c0iu12, (String) it.next())) {
            }
        }
        return false;
        return true;
    }

    private void addUnmatched(RenamedArrayMap<View, C0IU1> renamedArrayMap, RenamedArrayMap<View, C0IU1> renamedArrayMap2) {
        for (int i = 0; i < renamedArrayMap.size(); i++) {
            C0IU1 c0iu1ValueAt = renamedArrayMap.valueAt(i);
            if (isValidTarget(c0iu1ValueAt.LIZIZ)) {
                this.mStartValuesList.add(c0iu1ValueAt);
                this.mEndValuesList.add(null);
            }
        }
        for (int i2 = 0; i2 < renamedArrayMap2.size(); i2++) {
            C0IU1 c0iu1ValueAt2 = renamedArrayMap2.valueAt(i2);
            if (isValidTarget(c0iu1ValueAt2.LIZIZ)) {
                this.mEndValuesList.add(c0iu1ValueAt2);
                this.mStartValuesList.add(null);
            }
        }
    }

    private void matchStartAndEnd(C1CHV c1chv, C1CHV c1chv2) {
        RenamedArrayMap<View, C0IU1> renamedArrayMap = new RenamedArrayMap<>(c1chv.LIZ);
        RenamedArrayMap<View, C0IU1> renamedArrayMap2 = new RenamedArrayMap<>(c1chv2.LIZ);
        int i = 0;
        while (true) {
            int[] iArr = this.mMatchOrder;
            if (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 == 4) {
                                matchItemIds(renamedArrayMap, renamedArrayMap2, c1chv.LIZJ, c1chv2.LIZJ);
                            }
                        } else {
                            matchIds(renamedArrayMap, renamedArrayMap2, c1chv.LIZIZ, c1chv2.LIZIZ);
                        }
                    } else {
                        matchNames(renamedArrayMap, renamedArrayMap2, c1chv.LIZLLL, c1chv2.LIZLLL);
                    }
                } else {
                    matchInstances(renamedArrayMap, renamedArrayMap2);
                }
                i++;
            } else {
                addUnmatched(renamedArrayMap, renamedArrayMap2);
                return;
            }
        }
    }

    public Transition excludeTarget(int i, boolean z) {
        this.mTargetIdExcludes = excludeId(this.mTargetIdExcludes, i, z);
        return this;
    }

    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2231881CGx.LIZIZ);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        long jLIZLLL = C2232091CHs.LIZLLL(typedArrayObtainStyledAttributes, xmlPullParser, "duration", 1, -1);
        if (jLIZLLL >= 0) {
            setDuration(jLIZLLL);
        }
        long jLIZLLL2 = C2232091CHs.LIZLLL(typedArrayObtainStyledAttributes, xmlPullParser, "startDelay", 2, -1);
        if (jLIZLLL2 > 0) {
            setStartDelay(jLIZLLL2);
        }
        int iLJ = C2232091CHs.LJ(typedArrayObtainStyledAttributes, xmlPullParser, "interpolator", 0);
        if (iLJ > 0) {
            setInterpolator(AnimationUtils.loadInterpolator(context, iLJ));
        }
        String strLJFF = C2232091CHs.LJFF(typedArrayObtainStyledAttributes, xmlPullParser, "matchOrder", 3);
        if (strLJFF != null) {
            setMatchOrder(parseMatchOrder(strLJFF));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void captureHierarchy(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.mTargetIdExcludes;
        if (arrayList != null && arrayList.contains(Integer.valueOf(id))) {
            return;
        }
        ArrayList<View> arrayList2 = this.mTargetExcludes;
        if (arrayList2 != null && arrayList2.contains(view)) {
            return;
        }
        ArrayList<Class> arrayList3 = this.mTargetTypeExcludes;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            for (int i = 0; i < size; i++) {
                if (this.mTargetTypeExcludes.get(i).isInstance(view)) {
                    return;
                }
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            C0IU1 c0iu1 = new C0IU1();
            c0iu1.LIZIZ = view;
            if (z) {
                captureStartValues(c0iu1);
            } else {
                captureEndValues(c0iu1);
            }
            c0iu1.LIZJ.add(this);
            capturePropagationValues(c0iu1);
            if (z) {
                addViewValues(this.mStartValues, view, c0iu1);
            } else {
                addViewValues(this.mEndValues, view, c0iu1);
            }
        }
        if (view instanceof ViewGroup) {
            ArrayList<Integer> arrayList4 = this.mTargetIdChildExcludes;
            if (arrayList4 != null && arrayList4.contains(Integer.valueOf(id))) {
                return;
            }
            ArrayList<View> arrayList5 = this.mTargetChildExcludes;
            if (arrayList5 != null && arrayList5.contains(view)) {
                return;
            }
            ArrayList<Class> arrayList6 = this.mTargetTypeChildExcludes;
            if (arrayList6 != null) {
                int size2 = arrayList6.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    if (this.mTargetTypeChildExcludes.get(i2).isInstance(view)) {
                        return;
                    }
                }
            }
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                captureHierarchy(viewGroup.getChildAt(i3), z);
            }
        }
    }

    public void captureValues(ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class> arrayList2;
        RenamedArrayMap<String, String> renamedArrayMap;
        clearValues(z);
        if ((this.mTargetIds.size() > 0 || this.mTargets.size() > 0) && (((arrayList = this.mTargetNames) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetTypes) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.mTargetIds.size(); i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.mTargetIds.get(i).intValue());
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    C0IU1 c0iu1 = new C0IU1();
                    c0iu1.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (z) {
                        captureStartValues(c0iu1);
                    } else {
                        captureEndValues(c0iu1);
                    }
                    c0iu1.LIZJ.add(this);
                    capturePropagationValues(c0iu1);
                    if (z) {
                        addViewValues(this.mStartValues, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c0iu1);
                    } else {
                        addViewValues(this.mEndValues, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c0iu1);
                    }
                }
            }
            for (int i2 = 0; i2 < this.mTargets.size(); i2++) {
                View view = this.mTargets.get(i2);
                C0IU1 c0iu12 = new C0IU1();
                c0iu12.LIZIZ = view;
                if (z) {
                    captureStartValues(c0iu12);
                } else {
                    captureEndValues(c0iu12);
                }
                c0iu12.LIZJ.add(this);
                capturePropagationValues(c0iu12);
                if (z) {
                    addViewValues(this.mStartValues, view, c0iu12);
                } else {
                    addViewValues(this.mEndValues, view, c0iu12);
                }
            }
        } else {
            captureHierarchy(viewGroup, z);
        }
        if (!z && (renamedArrayMap = this.mNameOverrides) != null) {
            int size = renamedArrayMap.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList3.add(this.mStartValues.LIZLLL.remove(this.mNameOverrides.keyAt(i3)));
            }
            for (int i4 = 0; i4 < size; i4++) {
                Object obj = arrayList3.get(i4);
                if (obj != null) {
                    this.mStartValues.LIZLLL.put(this.mNameOverrides.valueAt(i4), obj);
                }
            }
        }
    }

    public static <T> ArrayList<T> excludeObject(ArrayList<T> arrayList, T t2, boolean z) {
        if (t2 != null) {
            if (z) {
                return C2126008El.LIZ(t2, arrayList);
            }
            return C2126008El.LIZIZ(t2, arrayList);
        }
        return arrayList;
    }

    private ArrayList<Class> excludeType(ArrayList<Class> arrayList, Class cls, boolean z) {
        if (cls != null) {
            if (z) {
                return C2126008El.LIZ(cls, arrayList);
            }
            return C2126008El.LIZIZ(cls, arrayList);
        }
        return arrayList;
    }

    private ArrayList<View> excludeView(ArrayList<View> arrayList, View view, boolean z) {
        if (view != null) {
            if (z) {
                return C2126008El.LIZ(view, arrayList);
            }
            return C2126008El.LIZIZ(view, arrayList);
        }
        return arrayList;
    }

    private ArrayList<Integer> excludeId(ArrayList<Integer> arrayList, int i, boolean z) {
        if (i > 0) {
            if (z) {
                return C2126008El.LIZ(Integer.valueOf(i), arrayList);
            }
            return C2126008El.LIZIZ(Integer.valueOf(i), arrayList);
        }
        return arrayList;
    }

    public static boolean isValueChanged(C0IU1 c0iu1, C0IU1 c0iu12, String str) {
        Object obj = ((HashMap) c0iu1.LIZ).get(str);
        Object obj2 = ((HashMap) c0iu12.LIZ).get(str);
        if (obj == null) {
            if (obj2 == null) {
                return false;
            }
            return true;
        }
        if (obj2 != null) {
            return !obj.equals(obj2);
        }
        return true;
    }

    public static void addViewValues(C1CHV c1chv, View view, C0IU1 c0iu1) {
        c1chv.LIZ.put(view, c0iu1);
        int id = view.getId();
        if (id >= 0) {
            if (c1chv.LIZIZ.indexOfKey(id) >= 0) {
                c1chv.LIZIZ.put(id, null);
            } else {
                c1chv.LIZIZ.put(id, view);
            }
        }
        String transitionName = ViewCompat.getTransitionName(view);
        if (transitionName != null) {
            if (c1chv.LIZLLL.containsKey(transitionName)) {
                c1chv.LIZLLL.put(transitionName, null);
            } else {
                c1chv.LIZLLL.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (c1chv.LIZJ.indexOfKey(itemIdAtPosition) >= 0) {
                    View view2 = c1chv.LIZJ.get(itemIdAtPosition);
                    if (view2 != null) {
                        ViewCompat.setHasTransientState(view2, false);
                        c1chv.LIZJ.put(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                ViewCompat.setHasTransientState(view, true);
                c1chv.LIZJ.put(itemIdAtPosition, view);
            }
        }
    }

    private void matchIds(RenamedArrayMap<View, C0IU1> renamedArrayMap, RenamedArrayMap<View, C0IU1> renamedArrayMap2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View viewValueAt = sparseArray.valueAt(i);
            if (viewValueAt != null && isValidTarget(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && isValidTarget(view)) {
                C0IU1 c0iu1 = renamedArrayMap.get(viewValueAt);
                C0IU1 c0iu12 = renamedArrayMap2.get(view);
                if (c0iu1 != null && c0iu12 != null) {
                    this.mStartValuesList.add(c0iu1);
                    this.mEndValuesList.add(c0iu12);
                    renamedArrayMap.remove(viewValueAt);
                    renamedArrayMap2.remove(view);
                }
            }
        }
    }

    private void matchItemIds(RenamedArrayMap<View, C0IU1> renamedArrayMap, RenamedArrayMap<View, C0IU1> renamedArrayMap2, RenamedLongSparseArray<View> renamedLongSparseArray, RenamedLongSparseArray<View> renamedLongSparseArray2) {
        View view;
        int size = renamedLongSparseArray.size();
        for (int i = 0; i < size; i++) {
            View viewValueAt = renamedLongSparseArray.valueAt(i);
            if (viewValueAt != null && isValidTarget(viewValueAt) && (view = renamedLongSparseArray2.get(renamedLongSparseArray.keyAt(i))) != null && isValidTarget(view)) {
                C0IU1 c0iu1 = renamedArrayMap.get(viewValueAt);
                C0IU1 c0iu12 = renamedArrayMap2.get(view);
                if (c0iu1 != null && c0iu12 != null) {
                    this.mStartValuesList.add(c0iu1);
                    this.mEndValuesList.add(c0iu12);
                    renamedArrayMap.remove(viewValueAt);
                    renamedArrayMap2.remove(view);
                }
            }
        }
    }

    private void matchNames(RenamedArrayMap<View, C0IU1> renamedArrayMap, RenamedArrayMap<View, C0IU1> renamedArrayMap2, RenamedArrayMap<String, View> renamedArrayMap3, RenamedArrayMap<String, View> renamedArrayMap4) {
        View view;
        int size = renamedArrayMap3.size();
        for (int i = 0; i < size; i++) {
            View viewValueAt = renamedArrayMap3.valueAt(i);
            if (viewValueAt != null && isValidTarget(viewValueAt) && (view = renamedArrayMap4.get(renamedArrayMap3.keyAt(i))) != null && isValidTarget(view)) {
                C0IU1 c0iu1 = renamedArrayMap.get(viewValueAt);
                C0IU1 c0iu12 = renamedArrayMap2.get(view);
                if (c0iu1 != null && c0iu12 != null) {
                    this.mStartValuesList.add(c0iu1);
                    this.mEndValuesList.add(c0iu12);
                    renamedArrayMap.remove(viewValueAt);
                    renamedArrayMap2.remove(view);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void createAnimators(android.view.ViewGroup r21, X.C1CHV r22, X.C1CHV r23, java.util.ArrayList<X.C0IU1> r24, java.util.ArrayList<X.C0IU1> r25) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.createAnimators(android.view.ViewGroup, X.1CHV, X.1CHV, java.util.ArrayList, java.util.ArrayList):void");
    }
}
