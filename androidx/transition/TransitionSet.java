package androidx.transition;

import X.C0IU1;
import X.C1ARF;
import X.C1CH5;
import X.C1CHV;
import X.C1CHZ;
import X.C2231881CGx;
import X.C2232091CHs;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes43.dex */
public class TransitionSet extends Transition {
    public ArrayList<Transition> a;
    public boolean b;
    public int c;
    public boolean d;
    public int e;

    @Override // androidx.transition.Transition
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo86clone() {
        return mo86clone();
    }

    public TransitionSet() {
        this.a = new ArrayList<>();
        this.b = true;
        this.d = false;
        this.e = 0;
    }

    @Override // androidx.transition.Transition
    public final void cancel() {
        super.cancel();
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            this.a.get(i).cancel();
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: clone */
    public final Transition mo86clone() {
        TransitionSet transitionSet = (TransitionSet) super.mo86clone();
        transitionSet.a = new ArrayList<>();
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            transitionSet.addTransition(this.a.get(i).mo86clone());
        }
        return transitionSet;
    }

    @Override // androidx.transition.Transition
    public final void runAnimators() {
        if (this.a.isEmpty()) {
            start();
            end();
            return;
        }
        TransitionListenerAdapter transitionListenerAdapter = new TransitionListenerAdapter(this) { // from class: X.1CHR
            public final TransitionSet a;

            {
                this.a = this;
            }

            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            public final void onTransitionStart(Transition transition) {
                TransitionSet transitionSet = this.a;
                if (!transitionSet.d) {
                    transitionSet.start();
                    this.a.d = true;
                }
            }

            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            public final void onTransitionEnd(Transition transition) {
                TransitionSet transitionSet = this.a;
                int i = transitionSet.c - 1;
                transitionSet.c = i;
                if (i == 0) {
                    transitionSet.d = false;
                    transitionSet.end();
                }
                transition.removeListener(this);
            }
        };
        Iterator<Transition> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().addListener(transitionListenerAdapter);
        }
        this.c = this.a.size();
        if (!this.b) {
            for (int i = 1; i < this.a.size(); i++) {
                Transition transition = this.a.get(i - 1);
                final Transition transition2 = this.a.get(i);
                transition.addListener(new TransitionListenerAdapter() { // from class: X.1CH7
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    public final void onTransitionEnd(Transition transition3) {
                        transition2.runAnimators();
                        transition3.removeListener(this);
                    }
                });
            }
            Transition transition3 = this.a.get(0);
            if (transition3 != null) {
                transition3.runAnimators();
                return;
            }
            return;
        }
        Iterator<Transition> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().runAnimators();
        }
    }

    @Override // androidx.transition.Transition
    public final /* bridge */ /* synthetic */ Transition addListener(Transition.TransitionListener transitionListener) {
        addListener(transitionListener);
        return this;
    }

    @Override // androidx.transition.Transition
    public final /* bridge */ /* synthetic */ Transition addTarget(View view) {
        addTarget(view);
        return this;
    }

    @Override // androidx.transition.Transition
    public final Transition removeListener(Transition.TransitionListener transitionListener) {
        super.removeListener(transitionListener);
        return this;
    }

    @Override // androidx.transition.Transition
    public final /* bridge */ /* synthetic */ Transition removeTarget(View view) {
        LIZJ(view);
        return this;
    }

    @Override // androidx.transition.Transition
    public final /* bridge */ /* synthetic */ Transition setDuration(long j) {
        setDuration(j);
        return this;
    }

    @Override // androidx.transition.Transition
    public final /* bridge */ /* synthetic */ Transition setInterpolator(TimeInterpolator timeInterpolator) {
        LJFF(timeInterpolator);
        return this;
    }

    @Override // androidx.transition.Transition
    public final Transition setStartDelay(long j) {
        super.setStartDelay(j);
        return this;
    }

    @Override // androidx.transition.Transition
    public TransitionSet addListener(Transition.TransitionListener transitionListener) {
        super.addListener(transitionListener);
        return this;
    }

    @Override // androidx.transition.Transition
    public final /* bridge */ /* synthetic */ Transition addTarget(String str) {
        LIZ(str);
        return this;
    }

    public final TransitionSet LIZ(String str) {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).addTarget(str);
        }
        super.addTarget(str);
        return this;
    }

    public final Transition LIZIZ(int i) {
        if (i >= 0 && i < this.a.size()) {
            return this.a.get(i);
        }
        return null;
    }

    public final TransitionSet LIZJ(View view) {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).removeTarget(view);
        }
        super.removeTarget(view);
        return this;
    }

    @Override // androidx.transition.Transition
    public final Transition addTarget(Class cls) {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).addTarget(cls);
        }
        super.addTarget(cls);
        return this;
    }

    @Override // androidx.transition.Transition
    public final void capturePropagationValues(C0IU1 c0iu1) {
        super.capturePropagationValues(c0iu1);
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            this.a.get(i).capturePropagationValues(c0iu1);
        }
    }

    @Override // androidx.transition.Transition
    public final void forceToEnd(ViewGroup viewGroup) {
        super.forceToEnd(viewGroup);
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            this.a.get(i).forceToEnd(viewGroup);
        }
    }

    @Override // androidx.transition.Transition
    public final void pause(View view) {
        super.pause(view);
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            this.a.get(i).pause(view);
        }
    }

    @Override // androidx.transition.Transition
    public final Transition removeTarget(String str) {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).removeTarget(str);
        }
        super.removeTarget(str);
        return this;
    }

    @Override // androidx.transition.Transition
    public final void resume(View view) {
        super.resume(view);
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            this.a.get(i).resume(view);
        }
    }

    @Override // androidx.transition.Transition
    public final void setCanRemoveViews(boolean z) {
        super.setCanRemoveViews(z);
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            this.a.get(i).setCanRemoveViews(z);
        }
    }

    @Override // androidx.transition.Transition
    public final Transition setSceneRoot(ViewGroup viewGroup) {
        super.setSceneRoot(viewGroup);
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            this.a.get(i).setSceneRoot(viewGroup);
        }
        return this;
    }

    public final TransitionSet LJFF(TimeInterpolator timeInterpolator) {
        this.e |= 1;
        ArrayList<Transition> arrayList = this.a;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.a.get(i).setInterpolator(timeInterpolator);
            }
        }
        super.setInterpolator(timeInterpolator);
        return this;
    }

    @Override // androidx.transition.Transition
    public final Transition addTarget(int i) {
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            this.a.get(i2).addTarget(i);
        }
        super.addTarget(i);
        return this;
    }

    @Override // androidx.transition.Transition
    public final void captureEndValues(C0IU1 c0iu1) {
        if (isValidTarget(c0iu1.LIZIZ)) {
            Iterator<Transition> it = this.a.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.isValidTarget(c0iu1.LIZIZ)) {
                    next.captureEndValues(c0iu1);
                    c0iu1.LIZJ.add(next);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    public final void captureStartValues(C0IU1 c0iu1) {
        if (isValidTarget(c0iu1.LIZIZ)) {
            Iterator<Transition> it = this.a.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.isValidTarget(c0iu1.LIZIZ)) {
                    next.captureStartValues(c0iu1);
                    c0iu1.LIZJ.add(next);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    public final Transition removeTarget(int i) {
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            this.a.get(i2).removeTarget(i);
        }
        super.removeTarget(i);
        return this;
    }

    @Override // androidx.transition.Transition
    public TransitionSet setDuration(long j) {
        super.setDuration(j);
        if (this.mDuration >= 0) {
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                this.a.get(i).setDuration(j);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    public final void setEpicenterCallback(C1CHZ c1chz) {
        super.setEpicenterCallback(c1chz);
        this.e |= 8;
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            this.a.get(i).setEpicenterCallback(c1chz);
        }
    }

    public TransitionSet setOrdering(int i) {
        if (i != 0) {
            if (i == 1) {
                this.b = false;
                return this;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid parameter for TransitionSet ordering: ");
            sb.append(i);
            throw new AndroidRuntimeException(StringBuilderCache.release(sb));
        }
        this.b = true;
        return this;
    }

    @Override // androidx.transition.Transition
    public final void setPathMotion(C1CH5 c1ch5) {
        super.setPathMotion(c1ch5);
        this.e |= 4;
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).setPathMotion(c1ch5);
        }
    }

    @Override // androidx.transition.Transition
    public final void setPropagation(C1ARF c1arf) {
        super.setPropagation(c1arf);
        this.e |= 2;
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            this.a.get(i).setPropagation(c1arf);
        }
    }

    @Override // androidx.transition.Transition
    public final String toString(String str) {
        String string = super.toString(str);
        for (int i = 0; i < this.a.size(); i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append("\n");
            Transition transition = this.a.get(i);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("  ");
            sb.append(transition.toString(StringBuilderCache.release(sb2)));
            string = StringBuilderCache.release(sb);
        }
        return string;
    }

    @Override // androidx.transition.Transition
    public TransitionSet addTarget(View view) {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).addTarget(view);
        }
        super.addTarget(view);
        return this;
    }

    public TransitionSet addTransition(Transition transition) {
        this.a.add(transition);
        transition.mParent = this;
        long j = this.mDuration;
        if (j >= 0) {
            transition.setDuration(j);
        }
        if ((this.e & 1) != 0) {
            transition.setInterpolator(getInterpolator());
        }
        if ((this.e & 2) != 0) {
            transition.setPropagation(getPropagation());
        }
        if ((this.e & 4) != 0) {
            transition.setPathMotion(getPathMotion());
        }
        if ((this.e & 8) != 0) {
            transition.setEpicenterCallback(getEpicenterCallback());
        }
        return this;
    }

    @Override // androidx.transition.Transition
    public final Transition removeTarget(Class cls) {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).removeTarget(cls);
        }
        super.removeTarget(cls);
        return this;
    }

    @Override // androidx.transition.Transition
    public final Transition excludeTarget(Class cls, boolean z) {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).excludeTarget(cls, z);
        }
        super.excludeTarget(cls, z);
        return this;
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList<>();
        this.b = true;
        this.d = false;
        this.e = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2231881CGx.LJII);
        setOrdering(C2232091CHs.LIZLLL(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "transitionOrdering", 0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.transition.Transition
    public final Transition excludeTarget(View view, boolean z) {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).excludeTarget(view, z);
        }
        super.excludeTarget(view, z);
        return this;
    }

    @Override // androidx.transition.Transition
    public final Transition excludeTarget(String str, boolean z) {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).excludeTarget(str, z);
        }
        super.excludeTarget(str, z);
        return this;
    }

    @Override // androidx.transition.Transition
    public final Transition excludeTarget(int i, boolean z) {
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            this.a.get(i2).excludeTarget(i, z);
        }
        super.excludeTarget(i, z);
        return this;
    }

    @Override // androidx.transition.Transition
    public final void createAnimators(ViewGroup viewGroup, C1CHV c1chv, C1CHV c1chv2, ArrayList<C0IU1> arrayList, ArrayList<C0IU1> arrayList2) {
        long startDelay = getStartDelay();
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            Transition transition = this.a.get(i);
            if (startDelay > 0 && (this.b || i == 0)) {
                long startDelay2 = transition.getStartDelay();
                if (startDelay2 > 0) {
                    transition.setStartDelay(startDelay2 + startDelay);
                } else {
                    transition.setStartDelay(startDelay);
                }
            }
            transition.createAnimators(viewGroup, c1chv, c1chv2, arrayList, arrayList2);
        }
    }
}
