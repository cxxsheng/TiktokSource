package androidx.navigation;

import androidx.navigation.NavDestination;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

/* loaded from: classes43.dex */
public abstract class Navigator<D extends NavDestination> {

    @Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @Retention(AnnotationRetention.RUNTIME)
    /* loaded from: classes44.dex */
    public @interface Name {
        String value();
    }

    public abstract D LIZ();
}
